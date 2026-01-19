package in.codingage.blooms.Controller;


import in.codingage.blooms.models.Blog;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class BlogController {

    private static List<Blog> blogs = new ArrayList<>();

    public Blog createBlog(Blog blog) {
        blog.setId(UUID.randomUUID().toString());
        blog.setCreatedDTTM(new Timestamp(System.currentTimeMillis()));
        blogs.add(blog);
        return blog;

    }



    public List<Blog> getAllBlogs() {
        return blogs;
    }

//    public static List<BlogController> getBlogs() {
//        return blogs;
//    }


    public Blog getBlogById(String id) {
        for (Blog blog : blogs) {
            if (blog.getId().equals(id)) {
                return blog;
            }
        }
        return null;
    }

//    private Object getId() {
//    }

    public Blog updateBlog(String id, Blog updatedBlog) {
        for (Blog blog : blogs) {
            if (blog.getId().equals(id)) {
                blog.setTitle(updatedBlog.getTitle());
                blog.setDescription(updatedBlog.getDescription());
                blog.setContent(updatedBlog.getContent());
                blog.setStatus(updatedBlog.getStatus());
                blog.setAuthorId(updatedBlog.getAuthorId());
                return blog;
            }
        }
        return null;
    }


    public boolean deleteBlog(String id) {
        return blogs.removeIf(blog -> blog.getId().equals(id));

    }
}
