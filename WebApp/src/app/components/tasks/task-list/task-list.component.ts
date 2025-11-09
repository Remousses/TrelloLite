import { Component, inject, Input, OnInit } from '@angular/core';
import { TaskService } from '../../../services/task.service';
import { Task } from '../../../models/task.model';
import { CommonModule } from '@angular/common';
import { MatCardModule } from '@angular/material/card';
import { CommentListComponent } from "../../comments/comment-list/comment-list.component";
import { TaskFormComponent } from "../task-form/task-form.component";
import { StatusFilterPipe } from '../../../pipes/status-filter.pipe';

@Component({
  selector: 'app-task-list',
  imports: [CommonModule, StatusFilterPipe, MatCardModule, CommentListComponent, TaskFormComponent],
  templateUrl: './task-list.component.html',
  styleUrls: ['./task-list.component.scss']
})
export class TaskListComponent implements OnInit {
  private readonly taskService = inject(TaskService);

  @Input() projectId!: number;
  tasks: Task[] = [];

  constructor() {}

  ngOnInit(): void {
    if (this.projectId) this.loadTasks();
  }

  loadTasks(): void {
    this.taskService.getByProject(this.projectId).subscribe({
      next: (data) => (this.tasks = data),
      error: (err) => console.error(err)
    });
  }

  changeStatus(task: Task, newStatus: string): void {
    this.taskService.updateStatus(task.id!, newStatus).subscribe({
      next: (updated) => {
        const index = this.tasks.findIndex((t) => t.id === updated.id);
        if (index !== -1) this.tasks[index] = updated;
      },
      error: (err) => console.error(err)
    });
  }
}
