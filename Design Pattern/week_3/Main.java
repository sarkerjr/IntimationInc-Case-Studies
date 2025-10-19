package week_3;

class Post {
  int id;
  String title;

  public Post(String title) {
    this.title = title;
  }
}


interface IPostRepository {
  Post getPost();
}


class PostRepository implements IPostRepository {
  public Post getPost() {
    return new Post("post 1");
  }
}


class CachedPostRepository implements IPostRepository {
  private Post post;
  private IPostRepository postRepository;

  public CachedPostRepository(IPostRepository postRepository) {
    this.postRepository = postRepository;
  }

  public Post getPost() {
    if (post == null) {
      post = postRepository.getPost();
    }
    return post;
  }
}
