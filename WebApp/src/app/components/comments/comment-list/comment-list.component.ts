import { Component, inject, Input, OnInit } from '@angular/core';
import { CommentService } from '../../../services/comment.service';
import { Comment } from '../../../models/comment.model';
import { CommonModule } from '@angular/common';
import { CommentFormComponent } from "../comment-form/comment-form.component";

@Component({
  selector: 'app-comment-list',
  imports: [CommonModule, CommentFormComponent],
  templateUrl: './comment-list.component.html',
  styleUrls: ['./comment-list.component.scss']
})
export class CommentListComponent implements OnInit {
  private readonly commentService = inject(CommentService);

  @Input() taskId!: number;
  comments: Comment[] = [];

  constructor() {}

  ngOnInit(): void {
    if (this.taskId) this.loadComments();
  }

  loadComments(): void {
    this.commentService.getByTask(this.taskId).subscribe({
      next: (data) => (this.comments = data),
      error: (err) => console.error(err)
    });
  }
}
