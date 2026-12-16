package model;

public enum OrderStatus {
    NEW, PREPARING, PREPARED;

    public OrderStatus next(){
        return switch(this){
            case NEW -> PREPARING;
            case PREPARING -> PREPARED;
            case PREPARED -> throw new IllegalStateException("Order is already in final status!");
        };
    }


}
