package in.springarchitect.grid07.repository;

import in.springarchitect.grid07.entity.PostLike;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostLikeRepository extends JpaRepository<PostLike, Long> {
    boolean existsByUserIdAndPost_Id(Long userId, Long postId);
}
