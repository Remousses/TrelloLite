import { Component, Input } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { CommentService } from '../../../services/comment.service';
import { MatFormFieldModule } from '@angular/material/form-field';

@Component({
  selector: 'app-comment-form',
  imports: [ReactiveFormsModule, MatFormFieldModule],
  templateUrl: './comment-form.component.html',
  styleUrls: ['./comment-form.component.scss']
})
export class CommentFormComponent {
  @Input() taskId!: number;
  form: FormGroup;

  constructor(private readonly fb: FormBuilder, private readonly commentService: CommentService) {
    this.form = this.fb.group({
      content: ['', Validators.required]
    });
  }

  onSubmit(): void {
    if (this.form.invalid || !this.taskId) return;

    const comment = { ...this.form.value, taskId: this.taskId };
    this.commentService.create(comment).subscribe({
      next: () => {
        this.form.reset();
      },
      error: (err) => console.error(err)
    });
  }
}
