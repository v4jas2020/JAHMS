package com.jahms.database;

import com.jahms.models.Member;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;


public class MemberRepository {
    private final ObservableList<Member> registry = FXCollections.observableArrayList();

    public void remove(Member entry) {
        registry.remove(entry);
    }

    public ObservableList<Member> getMembers() {return registry;}

    public void add(Member entry) {registry.add(entry);}

    public void replace(Member previous, Member revised) {
        int position = registry.indexOf(previous);

        if (position >= 0) {
            registry.set(position, revised);
        }
    }

}
