import { User } from "./user.model";

export interface Task {
  id?: number;
  title: string;
  description?: string;
  status: string;
  priority: string;
  dueDate: string;
  createdBy: User;
  assignedTo?: User;
  createdAt: string;
  updatedAt: string;
  comments: Comment[];
}