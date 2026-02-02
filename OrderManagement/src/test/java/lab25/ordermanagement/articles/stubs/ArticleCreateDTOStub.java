package lab25.ordermanagement.articles.stubs;

import lab25.ordermanagement.articles.dto.ArticleCreateDTO;

import static lab25.ordermanagement.articles.enums.ArticleType.PHYSICAL_PRODUCT;

public interface ArticleCreateDTOStub {
    static ArticleCreateDTO build(int i){
        return new ArticleCreateDTO(
                PHYSICAL_PRODUCT,
                "Article " + i,
                "1111" + i,
                "0" + i
        );
    }
}
