import { Component, inject, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { CommonModule } from '@angular/common';
import { ProjectService } from '../../../services/project.service';
import { Project } from '../../../models/project.model';
import { MatCardModule } from '@angular/material/card';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { TaskListComponent } from "../../tasks/task-list/task-list.component";
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-project-details',
  imports: [CommonModule, FormsModule, MatCardModule, MatFormFieldModule, MatInputModule, TaskListComponent],
  templateUrl: './project-details.component.html',
  styleUrls: ['./project-details.component.scss']
})
export class ProjectDetailsComponent implements OnInit {
  private readonly route = inject(ActivatedRoute);
  private readonly projectService = inject(ProjectService);

  project?: Project;
  inviteEmail: string = '';

  constructor() {}

  ngOnInit(): void {
    const id = Number(this.route.snapshot.paramMap.get('id'));
    if (id) this.loadProject(id);
  }

  loadProject(id: number): void {
    this.projectService.getById(id).subscribe({
      next: (data) => (this.project = data),
      error: (err) => console.error(err)
    });
  }

  inviteMember(): void {
    if (!this.project?.id || !this.inviteEmail) return;
    this.projectService.inviteMember(this.project.id, this.inviteEmail).subscribe({
      next: () => {
        alert(`Invitation envoyée à ${this.inviteEmail}`);
        this.inviteEmail = '';
      },
      error: (err) => console.error(err)
    });
  }
}
