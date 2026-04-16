package com.simplicite.objects.Training;

import java.util.*;

import com.simplicite.util.*;
import com.simplicite.util.exceptions.*;
import com.simplicite.util.tools.*;

/** Business object TrnProduct */
public class TrnProduct extends ObjectDB {
    private static final long serialVersionUID = 1L;

    public void increaseStock() {
        ObjectField prdStock = this.getField("trnPrdStock");
        prdStock.setValue(prdStock.getInt(0) + 10);
        save();
    }
}
