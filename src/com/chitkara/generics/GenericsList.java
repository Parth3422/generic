package com.chitkara.generics;

public class GenericsList<T> {
    static void main(String[] args) {
        private T[] items = (T[]) new Object[10];
        private int count;
    }

    public voud add(T item){
        items[count] =item;
        count++;
    }

    public T get(int index){
        return items[index];
    }
}

