package com.simplicite.objects.Training;

import java.util.*;

import com.simplicite.util.*;
import com.simplicite.util.exceptions.*;
import com.simplicite.util.tools.*;

/** Business object TrnOrder */
public class TrnOrder extends ObjectDB {
    private static final long serialVersionUID = 1L;

    @Override
    public List<String> postValidate() {
        List<String> msgs = new ArrayList<>();
        if (getField("trnOrdQuantity").getInt(0) <= 0) {
            // Add an error message
            msgs.add(Message.formatError("Invalid quantity", null, "trnOrdQuantity"));
        }
        // Check : quantity > stock
        if (getField("trnOrdQuantity").getInt(0) > getField("trnPrdStock").getInt(0)) {
            msgs.add(Message.formatError("Insufficient stock", null, "trnOrdQuantity"));
        }
        return msgs;
    }

    @Override
    public String postUpdate() {
        Grant g = getGrant();
        // Get the TrnProduct's temporary instance
        ObjectDB prd = g.getTmpObject("TrnProduct");
        // Pending -> Validated state transition
        if ("P".equals(getOldStatus()) && "V".equals(getStatus())) {
            try {
                synchronized (prd.getLock()) {
                    // select = load into the instance the values in the database corresponding to a
                    // technical key (id)
                    prd.select(getFieldValue("trnOrdPrdId"));
                    // read the quantity ordered on the current instance and the stock of the
                    // product on the loaded instance
                    int orderedQuantity = getField("trnOrdQuantity").getInt(0);
                    int stock = prd.getField("trnPrdStock").getInt(0);
                    // change the stock quantity of the loaded instance
                    prd.getField("trnPrdStock").setValue(stock - orderedQuantity);
                    // write the instances data into the database
                    prd.getTool().validateAndSave();
                }
            } catch (ValidateException | SaveException e) {
                AppLog.error(e, g);
            }
        }
        return super.postUpdate();
    }
}
