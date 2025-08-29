package com.gyanvi.bajaj;

import jakarta.validation.constraints.NotNull;
import java.util.List;

public class Request {
    @NotNull
    private List<String> data;

    public List<String> getData() { return data; }
    public void setData(List<String> data) { this.data = data; }
}
