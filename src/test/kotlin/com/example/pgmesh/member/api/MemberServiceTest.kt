package com.example.pgmesh.member.api

import com.example.pgmesh.member.domain.Member
import com.example.pgmesh.member.domain.MemberRepository
import io.kotest.core.spec.style.BehaviorSpec
import io.kotest.matchers.shouldBe
import io.mockk.clearMocks
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.jupiter.api.Assertions.*

class MemberServiceTest : BehaviorSpec({

    val memberRepository = mockk<MemberRepository>()
    val memberService = MemberService(memberRepository)

    afterTest {
        clearMocks(memberRepository)
    }

    Given("회원 가입") {
        val request = JoinMemberRequest(
            email = "test@email.com",
            name = "name",
            address = "address",
        )

        every { memberRepository.findByEmail(request.email) } returns null
        every { memberRepository.save(any()) } returns Member(
            email = request.email,
            name = request.name,
            address = request.address,
        ).apply { id = 1L }

        When("회원 가입 시도") {
            val response = memberService.join(request)
            Then("회원 정보가 반환, ID 는 null 아님") {
                response.id shouldBe 1L
                response.email shouldBe request.email
                verify(exactly = 1) { memberRepository.save(any()) }
            }
        }

    }

}){

}