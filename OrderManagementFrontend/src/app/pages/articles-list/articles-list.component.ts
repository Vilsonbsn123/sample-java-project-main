import {Component, inject} from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { ArticleControllerService } from '@generated/ordermanagement/api/articleController.service';
import { ArticleDTO, PageArticleDTO } from '@generated/ordermanagement/model/models';
import {TranslatePipe} from "@ngx-translate/core";
import { MatDialog, MatDialogModule } from '@angular/material/dialog';
import { MatTableModule } from "@angular/material/table";
import { NewArticleDialogComponent } from '../../dialogs/new-article-dialog/new-article-dialog.component';
import {AuthService} from "../../auth.service";

@Component({
  selector: 'app-articles-list',
  standalone: true,
  imports: [CommonModule, RouterLink, TranslatePipe, MatTableModule, MatDialogModule],
  templateUrl: './articles-list.component.html',
  styleUrl: './articles-list.component.scss'
})
export class ArticlesListComponent {
  articles: ArticleDTO[] = [];
  loading = true;
  error: string | undefined;
  tableColumns: string[] = ['id', 'name', 'articleNumber', 'type'];
  private readonly authService = inject(AuthService);

  constructor(private api: ArticleControllerService, private dialog: MatDialog) {
    this.api.listArticles({ page: 0, size: 50 }).subscribe({
      next: (page: PageArticleDTO) => {
        this.articles = page.content ?? [];
        this.loading = false;
      },
      error: () => {
        this.error = 'Failed to load articles';
        this.loading = false;
      }
    });
  }

  openCreate() {
    const ref = this.dialog.open(NewArticleDialogComponent, {
      width: '520px',
      data: { article: undefined }
    });
    ref.afterClosed().subscribe(result => {
      if (result && result.updated) {
        this.articles = [...this.articles, result.article];
      }
    });
  }

  canCreate() {
    return this.authService.isAdmin();
  }
}
