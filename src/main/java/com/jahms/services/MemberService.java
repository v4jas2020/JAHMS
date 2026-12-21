package com.jahms.services;

import com.jahms.database.MemberRepository;
import com.jahms.models.Member;
import java.util.UUID;
import java.time.LocalDate;
import javafx.collections.ObservableList;


public class MemberService {

    private final MemberRepository ledger = new MemberRepository();

    public  ObservableList<Member> getMembers() {return ledger.getMembers();}

    public void removeMember(Member entry) {ledger.remove(entry);}

    public void addMember (String alias, String remarks) {
        if (alias == null || alias.isBlank()) {
            throw new IllegalArgumentException("alias is null or empty");
        }


        String key = UUID.randomUUID().toString();
        LocalDate registeredOn = LocalDate.now();
        LocalDate joinedOn = LocalDate.now();

        Member freshEntry = new Member(
                remarks,
                null,
                alias.trim(),
                key,
                registeredOn
        );
        ledger.add(freshEntry);
    }

    public void editMember(Member entry, String alias, String remarks) {
        if (alias == null || alias.isBlank()) {
            throw new IllegalArgumentException("alias is null or empty");
        }

        Member revised = new Member(
                remarks,
                entry.lastRegistered(),
                alias.trim(),
                entry.memberKey(),
                entry.joinedOn()
        );
        ledger.replace(entry, revised);
    }
}
