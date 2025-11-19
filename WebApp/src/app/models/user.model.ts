import { Project } from "./project.model";

export interface User {
  id?: number;
  name: string;
  email: string;
  role: string;
  createAt: string;
  createdProjects?: Project;
}