package uz.sd.ragapplangchain4j.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import uz.sd.ragapplangchain4j.entity.DocumentEntity;

public interface DocumentRepository extends JpaRepository<DocumentEntity ,Long> {
}
