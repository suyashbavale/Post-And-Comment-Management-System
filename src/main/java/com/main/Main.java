package com.main;

import javax.persistence.Entity;
import javax.persistence.EntityManager;

import com.dao.CommentDao;
import com.dao.PostDao;
import com.entity.User;
import com.util.Connection;
import com.util.InputStream;

public class Main {
	public static void main(String[] args) {
		EntityManager entityManager = Connection.getEntityManager();
		
		System.out.println("Let's perform operations on Blocks and posts.....");
		
		String menu ="""
				+ Welcome to QTalks....
				your own chating app... powered by the Qspiders Wakad.....
				What would you like to do...\n
				1. Performing Operations on Posts..
				2. Performing Operations in Comments..
				""";
				
				
		String posts = """
				\nNow give apropriate Input to perform Operations on Posts...
				1. To create new Post.
				2. Read single Post.
				3. Read all the Posts by using user id..
				4. Delete Post using Post id..
				""";
	
				
				String comments = """
				\nNow give apropriate Input to perform Operations on Comments...\n
				NOTE: Post has to be present before performing operations on Comments...\n
				1. To create new Comment.
				2. Read single Comment.
				3. Read all the Comments by using user id..
				4. Read all the Comments by using Post id..
				5. Delete Post using Post id..
				""";
		
		String decide = "NO";
		
		do {
			System.out.println(menu);
			Integer set = InputStream.getInteger("Enter Your Choice: ");
			switch(set) {
				case 1:
					System.out.println("What kind of Operation do you want to perform on Posts.");
					System.out.println(posts);
					
					Integer postOpe = InputStream.getInteger("\nHere You can Enter Your Choice: ");
					
					switch(postOpe) {
						case 1:
							System.out.println("To create new Post....\n\n");
							PostDao.createPost();
							break;
						case 2:
							System.out.println("To read single Post....\\n\\n");
							System.out.println(PostDao.readSingleposts(InputStream.getInteger("Enter the Post id to find that post: ")));
							break;
						case 3:
							System.out.println("To read all Post using User Id....\\n\\n");
							System.out.println(PostDao.readPost(InputStream.getInteger("Enter User id to fetch all the posts belongs to perticular user: ")));
							break;
						case 4:
							System.out.println("To delete Post....\\n\\n");
							PostDao.deletePost(InputStream.getInteger("Enter the Post id to delete: "));
							break;
						default:
							System.out.println("Enter valid Input!!!");
					}
					break;
				case 2:
					System.out.println("What kind of Operation do you want to perform on Comments.");
					System.out.println(comments);
					
					Integer commentOpe = InputStream.getInteger("\nHere You can Enter Your Choice: ");
					
					switch(commentOpe) {
						case 1:
							System.out.println("To create new Comment....\n\n");
							CommentDao.createComment();;
							break;
						case 2:
							System.out.println("To read single Comment....\\n\\n");
							System.out.println(CommentDao.readSingleComment(InputStream.getInteger("Enter the Post id to find that Comment: ")));
							break;
						case 3:
							System.out.println("To read all Comments using User Id....\\n\\n");
							System.out.println(CommentDao.readByUserId(InputStream.getInteger("Enter User id to fetch all the comments belongs to perticular user: ")));
							break;
						case 4:
							System.out.println("To read all Comments using Post Id....\\n\\n");
							System.out.println(CommentDao.readByPostId(InputStream.getInteger("Enter Post id to fetch all the comments belongs to perticular post: ")));
							break;
						case 5:
							System.out.println("To delete Comment....\\n\\n");
							CommentDao.deleteComment(InputStream.getInteger("Enter the Comment id to delete: "));
							break;
						default:
							System.out.println("Enter valid Input!!!");	
					}
					break;
				default: System.out.println("Enter Valid Input............");
			}
			System.out.println("\n\nDo You want to continue....\n");
			decide = InputStream.getString("Enter yes / no");
		}while(decide.toUpperCase().equals("YES"));
		
		System.out.println("\n\n Thanks To Visit !!!!!!!!!!!!!");
	}
}
