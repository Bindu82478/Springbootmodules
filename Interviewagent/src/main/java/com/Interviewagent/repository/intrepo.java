package com.Interviewagent.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.Interviewagent.entity.Interviewvector;

import jakarta.transaction.Transactional;
@Repository
public interface intrepo extends JpaRepository<Interviewvector, Long>{

	

	@Modifying
	@Transactional
	@NativeQuery(value = """
			INSERT INTO interview_vector (content, embedding, experience_level, topic)
			VALUES (:content, CAST(:embedding AS vector), :level, :topic)
			""")
	void insertWithEmbedding(@Param("content") String content, 
			@Param("embedding") String embedding, @Param("level") String level, 
			@Param("topic") String topic);
	

	@NativeQuery(value = """
			SELECT * FROM interview_vector
			WHERE embedding <=> CAST(:embedding AS vector) < :similarityThreshold
			ORDER BY embedding <=> CAST(:embedding AS vector)
			LIMIT :topK
			""")
	List<Interviewvector> findTopK(@Param("embedding") String queryEmbedding, 
                               @Param("topK") int topK, 
                               @Param("similarityThreshold") double similarityThreshold);

}
