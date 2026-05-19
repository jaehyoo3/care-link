package io.moduleapi.service;

import io.moduleapi.dto.ChatMessageRequest;
import io.modulecore.repository.ChatMessageRepository;
import io.modulecore.repository.ChatRoomRepository;
import io.modulecore.domain.ChatMessage;
import io.modulecore.domain.ChatRoom;
import io.modulecore.repository.MemberRepository;
import io.modulecore.domain.Member;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ChatService {

    private final ChatRoomRepository chatRoomRepository;
    private final ChatMessageRepository chatMessageRepository;
    private final MemberRepository memberRepository;

    @Transactional
    public Long sendMessage(String email, ChatMessageRequest request) {
        Member sender = memberRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("Sender not found"));

        ChatRoom chatRoom = chatRoomRepository.findById(request.chatRoomId())
                .orElseThrow(() -> new IllegalArgumentException("Chat room not found"));

        ChatMessage message = new ChatMessage(
                chatRoom,
                sender,
                request.messageType(),
                request.content()
        );

        return chatMessageRepository.save(message).getId();
    }
}

