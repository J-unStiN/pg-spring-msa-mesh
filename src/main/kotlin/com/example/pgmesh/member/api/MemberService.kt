package com.example.pgmesh.member.api

import com.example.pgmesh.member.domain.MemberRepository
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional(readOnly = true)
class MemberService(
    private val memberRepository: MemberRepository
) {

    @Transactional
    fun join(request: JoinMemberRequest): MemberResponse {
        memberRepository.findByEmail(request.email) ?: throw IllegalArgumentException("Email does not exist")
        val newMember = request.toEntity()
        val saveMember = memberRepository.save(newMember)
        return saveMember.toResponse()
    }

    fun getMember(memberId: Long): MemberResponse {
        val member = memberRepository.findByIdOrNull(memberId) ?: throw IllegalArgumentException("Member does not exist")
        return member.toResponse()
    }

}