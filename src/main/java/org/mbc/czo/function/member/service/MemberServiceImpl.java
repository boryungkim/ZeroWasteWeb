package org.mbc.czo.function.member.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.mbc.czo.function.member.constant.Role;
import org.mbc.czo.function.member.domain.Member;
import org.mbc.czo.function.member.dto.MemberFindIDDTO;
import org.mbc.czo.function.member.dto.MemberJoinDTO;
import org.mbc.czo.function.member.repository.MemberJpaRepository;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Log4j2
@Service
@RequiredArgsConstructor // final붙은 필드를 생성자로
public class MemberServiceImpl implements MemberService {

    private final ModelMapper modelMapper;  // 엔티티를 dto변환
    private final MemberJpaRepository memberJpaRepository;  // member db 처리용
    private final PasswordEncoder passwordEncoder;    // 패스워드 암호화

    @Override
    public void join(MemberJoinDTO memberJoinDTO) throws M_idExistException {

        String m_id = memberJoinDTO.getMid();
        boolean exist = memberJpaRepository.existsById(m_id); // 기존에 id 있는지 boolean return

        if(exist) {
            throw new M_idExistException(); // 중복id 처리용 예외처리 발생
        }

        // 진짜 회원가입처리
        Member member = modelMapper.map(memberJoinDTO, Member.class);
        // 엔티티                              dto

       // member.setM_password(memberJoinDTO.getM_password());
        member.setMpassword(passwordEncoder.encode(memberJoinDTO.getMpassword()));
        member.addRole(Role.USER);

        log.info("=============================");
        log.info(memberJoinDTO);
        log.info(member.toString());

        memberJpaRepository.save(member);
    }

    @Override
    public String findID(MemberFindIDDTO memberFindIDDTO) throws M_idExistException {

        log.info("=============================");
        log.info("MemberServiceImpl.findID");

        String m_name = memberFindIDDTO.getMname();
        String m_phoneNumber = memberFindIDDTO.getMphoneNumber();
        String resultID = memberJpaRepository.checkExistIDFromNameAndPhoneNumber(m_name,m_phoneNumber);

        if(resultID == null || resultID.isEmpty()){
            // 해당하는 정보가 db에 없으면
            throw new M_idExistException();
        }
        log.info(resultID);

        return  resultID;
    }


}
