import { Task } from "./task.model";
import { User } from "./user.model";

export interface Project {
  id?: number;
  name: string;
  description?: string;
  status: string;
  createBy: User;
  createdAt: string;
  members?: User[];
  tasks?: Task[];
}