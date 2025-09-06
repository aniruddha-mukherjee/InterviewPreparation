package com.Preparation.Code.Design.URLShortener;

import java.security.NoSuchAlgorithmException;

public interface IUrlGenerator {
    public String generate(String longUrl) throws NoSuchAlgorithmException;
}
