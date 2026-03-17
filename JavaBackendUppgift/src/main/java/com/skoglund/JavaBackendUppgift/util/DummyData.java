package com.skoglund.JavaBackendUppgift.util;

import com.skoglund.JavaBackendUppgift.entity.Address;
import com.skoglund.JavaBackendUppgift.entity.Member;
import com.skoglund.JavaBackendUppgift.repository.MemberRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DummyData implements CommandLineRunner {

    private final MemberRepository memberRepository;

    public DummyData(MemberRepository memberRepository){
        this.memberRepository = memberRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        Address address1 = new Address("Porsvägen", "19248", "Stockholm");
        Address address2 = new Address("Bråkmakargatan", "18139", "Karlstad");
        Address address3 = new Address("Kallekulagatan", "10150", "Sundsvall");
        Address address4 = new Address("Båtsmansvägen", "19248", "Stocholm");
        Address address5 = new Address("Hästgårdsplan", "22091", "Helsingborg");

        Member member1 = new Member("William", "Skoglund", address1, "william@s.se",
                "073-655-76-57", LocalDate.parse("2000-08-29"));
        Member member2 = new Member("David", "Karlsson", address2, "david.k@gmail.com",
                "072 212 98 48", LocalDate.parse("1971-02-10"));
        Member member3 = new Member("Josefine", "Skoglund", address3, "josse.skog@outlook.se",
                "0726215420", LocalDate.parse("1997-06-19"));
        Member member4 = new Member("Anna", "Richter", address4, "a@r.com",
                "070-771-72-90", LocalDate.parse("1970-06-14"));
        Member member5 = new Member("Ingrid", "Wilsson", address5, "ingrid.w@gmail.com",
                "070-021-90-24", LocalDate.parse("2004-10-19"));

        memberRepository.save(member1);
        memberRepository.save(member2);
        memberRepository.save(member3);
        memberRepository.save(member4);
        memberRepository.save(member5);

    }
}
