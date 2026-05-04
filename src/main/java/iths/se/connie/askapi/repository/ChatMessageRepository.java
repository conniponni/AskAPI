package iths.se.connie.askapi.repository;

import iths.se.connie.askapi.model.ChatMessage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChatMessageRepository extends JpaRepository<ChatMessage, Long> {
}
