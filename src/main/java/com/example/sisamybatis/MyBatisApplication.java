package com.example.sisamybatis;

import com.example.sisamybatis.mapper.MemberMapper;
import com.example.sisamybatis.model.Member;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class MyBatisApplication implements ApplicationRunner {
    private final MemberMapper memberMapper;


    @Override
    public void run(ApplicationArguments args) throws Exception {
//        log.info("{}", memberMapper.selectAll());
//        log.info("{}", memberMapper.selectById(2L));
//        log.info("{}", memberMapper.selectByEmail("MiyeongKong@hanbit.co.kr"));
//        log.info("{}", memberMapper.selectAllOrderByAgeAsc());
//        log.info("{}", memberMapper.selectAllOrderBy("name", "desc"));

        // insert
//        Member member = Member.builder()
//                .name("정혁")
//                .email("HyeokJung@hanbit.co.kr")
//                .age(10)
//                .build();
//        log.info("{}", memberMapper.insert(member));
//        log.info("{}", memberMapper.selectAll());

        // update
        log.info("{}", memberMapper.selectAll());
        Member member2 = Member.builder()
                .id(1L)
                .name("윤서준")
                .email("YSJ@hanbit.co.kr")
                .age(22)
                .build();
        log.info("{}", memberMapper.update(member2));
        log.info("{}", memberMapper.selectAll());

//        log.info("{}", memberMapper.deleteById(2L));
//        log.info("{}", memberMapper.selectAll());
    }
}