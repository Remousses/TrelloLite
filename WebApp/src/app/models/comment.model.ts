export interface Comment {
  id?: number;
  content: string;
  taskId: number;
  authorId?: number;
  createdAt?: string;
}