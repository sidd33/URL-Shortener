package com.urlshortner.shortner_service.service;

import org.springframework.stereotype.Service;

@Service
public class Base62Encoder {

    private static final String ALPHABET = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
    private static final int BASE = ALPHABET.length();

    public String encode(long num) {
        if(num == 0) {
            return String.valueOf(ALPHABET.charAt(0));
        }
        StringBuilder str = new StringBuilder();
        while(num > 0){
            str.append(ALPHABET.charAt((int)(num % BASE)));
            num /= BASE;
        }
        return str.reverse().toString();
    }

    public long decode(String str) {
        long num = 0;
        for(int i=0; i < str.length(); i++){
            num = num * BASE + ALPHABET.indexOf(str.charAt(i));
        }
        return num;
    }
}
