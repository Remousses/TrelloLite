import { Component, inject, Input } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { TaskService } from '../../../services/task.service';
import { MatCardModule } from '@angular/material/card';
import { MatFormField } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatOptionModule } from '@angular/material/core';
import { MatSelectModule } from '@angular/material/select';

@Component({
  selector: 'app-task-form',
  imports: [MatCardModule, ReactiveFormsModule, MatFormField, MatInputModule, MatSelectModule, MatOptionModule],
  templateUrl: './task-form.component.html',
  styleUrls: ['./task-form.component.scss']
})
export class TaskFormComponent {
  private readonly fb = inject(FormBuilder);
  private readonly taskService = inject(TaskService);

  @Input() projectId!: number;
  form: FormGroup;

  constructor() {
    this.form = this.fb.group({
      title: ['', Validators.required],
      description: [''],
      status: ['TODO', Validators.required]
    });
  }

  onSubmit(): void {
    if (this.form.invalid || !this.projectId) return;

    const newTask = { ...this.form.value, projectId: this.projectId };
    this.taskService.create(newTask).subscribe({
      next: () => {
        alert('Tâche ajoutée');
        this.form.reset({ status: 'TODO' });
      },
      error: (err) => console.error(err)
    });
  }
}
