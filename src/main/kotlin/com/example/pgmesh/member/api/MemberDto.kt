package com.example.pgmesh.member.api

import com.example.pgmesh.member.domain.Member

data class JoinMemberRequest(
    val email: String,
    val name: String,
    val address: String,
)

fun JoinMemberRequest.toEntity(): Member {
    return Member(
        email = this.email,
        name = this.name,
        address = this.address,
    )
}


data class MemberResponse(
    val id: Long,
    val email: String,
    val name: String,
)

fun Member.toResponse(): MemberResponse {
    return MemberResponse(
        id = this.id ?: -1,
        email = this.email,
        name = this.name,
    )
}