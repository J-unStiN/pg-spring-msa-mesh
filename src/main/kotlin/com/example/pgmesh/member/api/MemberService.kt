package com.example.pgmesh.member.api

import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional(readOnly = true)
class MemberService {

    @Transactional
    fun join(request: JoinMemberRequest): MemberResponse {

        print("회원가입로직처리: ${request.name}")
        return MemberResponse(
            id = 1L,
            email = request.email,
            name = request.name,
        )
    }

    fun getMember(memberId: Long): MemberResponse {

        print("회원조회로직처리: ${memberId}")
        return MemberResponse(
            id = memberId,
            email = "",
            name = "",
        )
    }

}