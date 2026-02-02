package lab25.ordermanagement.articles.services;

import lab25.ordermanagement.articles.dto.ArticleCreateDTO;
import lab25.ordermanagement.articles.dto.ArticleDTO;
import lab25.ordermanagement.articles.dto.ArticleUpdateDTO;
import lab25.ordermanagement.articles.enums.ArticleType;
import lab25.ordermanagement.articles.mapper.ArticleMapper;
import lab25.ordermanagement.articles.models.ArticleEntity;
import lab25.ordermanagement.articles.policies.ArticlePolicy;
import lab25.ordermanagement.articles.repositories.ArticleRepository;
import lab25.ordermanagement.articles.stubs.ArticleCreateDTOStub;
import lab25.ordermanagement.config.ServiceTest;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.test.context.support.WithMockUser;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ServiceTest
@ExtendWith(MockitoExtension.class)
public class ArticleCreateServiceTest {
    @Autowired
    private ArticleRepository articleRepository;
    @Autowired
    private ArticleMapper articleMapper;
    private ArticlePolicy articlePolicy = new ArticlePolicy();
    private ArticleCreateService articleCreateService;
    private ArticleCreateDTO article1 = ArticleCreateDTOStub.build(1);
    @BeforeEach
    void setUp() {
        articleCreateService = new ArticleCreateService(articleRepository, articleMapper, articlePolicy);
    }
    @AfterEach
    void tearDown() {
        articleRepository.deleteAll();
        SecurityContextHolder.getContext().setAuthentication(null);
    }
    @Test
    void updateArticle_throwsExceptionWhenUserIsNotLoggedIn() {
        assertThrows(AccessDeniedException.class, () -> {
            articleCreateService.createArticle(article1);
        });

        articleRepository.flush();

        List<ArticleEntity> articleEntityList = articleRepository.findAll();
        assertEquals(0, articleEntityList.size());
    }

    @Test
    @WithMockUser(username = "user", roles = {"USER"})
    void updateArticle_throwsExceptionWhenUserIsNotAllowed() {
        assertThrows(AccessDeniedException.class, () -> {
            articleCreateService.createArticle(article1);
        });

        articleRepository.flush();
        List<ArticleEntity> articleEntityList = articleRepository.findAll();
        assertEquals(0, articleEntityList.size());
    }

    @Nested
    @WithMockUser(username = "admin", roles = {"ADMIN"})
    class whenUserHasAdminPermission {
        @Test
        void updateArticle_updatesArticle() {
            ArticleDTO result = articleCreateService.createArticle(article1);

            assertEquals(article1.type(), result.type());
            assertEquals(article1.name(), result.name());
            assertEquals(article1.articleNumber(), result.articleNumber());
            assertEquals(article1.description(), result.description());

            articleRepository.findById(result.id()).ifPresent(createdArticle-> {
                assertEquals(article1.type(), createdArticle.getArticleType());
                assertEquals(article1.name(), createdArticle.getName());
                assertEquals(article1.articleNumber(), createdArticle.getArticleNumber());
                assertEquals(article1.description(), createdArticle.getDescription());
            });
        }
    }
}
