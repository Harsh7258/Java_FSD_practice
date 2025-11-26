package com.java.collectionsPrac;

import java.util.Objects;

public class Team {
    int tag;
    String name;
    String pos;
    int rank;

    public Team(){ }
    public Team(int tag, String name, String pos, int rank) {
        this.tag = tag;
        this.name = name;
        this.pos= pos;
        this.rank = rank;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Team team = (Team) o;
        return tag == team.tag && rank == team.rank && Objects.equals(name, team.name) && Objects.equals(pos, team.pos);
    }

    @Override
    public int hashCode() {
        return Objects.hash(tag, name, pos, rank);
    }

    @Override
    public String toString() {
        return "Team{" +
                "tag=" + tag +
                ", name='" + name + '\'' +
                ", sport='" + pos + '\'' +
                ", rank=" + rank +
                '}';
    }
}
