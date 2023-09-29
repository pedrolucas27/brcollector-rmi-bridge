package br.ufrn.lii.commonsdomain;

import java.io.Serializable;
import java.util.Date;

public class ProcessVariableSubscription implements Serializable {

    private long id;
    private String name;
    private boolean active;
    private float deadBand;
    private int rateTime;

    public ProcessVariableSubscription(String name, boolean active, float deadBand, int rateTime) {
        this.name = name;
        this.active = active;
        this.deadBand = deadBand;
        this.rateTime = rateTime;
        id = new Date().getTime();
    }

    public long getID() {
        return this.id;
    }

    public void setID(long idSubscription) {
        this.id = idSubscription;
    }

    public boolean isActive() {
        return active;
    }

    public float getDeadBand() {
        return deadBand;
    }

    public String getName() {
        return name;
    }

    public int getRateTime() {
        return rateTime;
    }

    @Override
    public String toString() {
        return name;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 29 * hash + (this.name != null ? this.name.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        boolean equal = false;

        if (obj != null && getClass() == obj.getClass()) {

            final ProcessVariableSubscription other = (ProcessVariableSubscription) obj;

            if ((this.name == null) ? (other.name != null) : this.name.equals(other.name)) {
                equal = true;
            }
        }

        return equal;
    }
}
