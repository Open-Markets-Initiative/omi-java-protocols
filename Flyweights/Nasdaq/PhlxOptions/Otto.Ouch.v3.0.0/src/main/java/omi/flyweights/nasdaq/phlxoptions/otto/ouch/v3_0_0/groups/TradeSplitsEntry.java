package omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.groups;

import omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.enums.Capacity;
import omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.enums.OpenClose;
import omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.enums.StockCapacity;
import omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.types.Codec;
import omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.types.Flyweight;
import omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Trade Splits.
 *
 * <p>
 * Trade Splits [1..10] of Modify Trade: clearing configuration for each party the trade is being split into
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class TradeSplitsEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 33;

    /**
     * Where {@link #allocQty()} starts, from the entry's start.
     */
    public static final int ALLOC_QTY_OFFSET = 0;

    /**
     * Where {@link #cmta()} starts, from the entry's start.
     */
    public static final int CMTA_OFFSET = 4;

    /**
     * Where {@link #clearingAccount()} starts, from the entry's start.
     */
    public static final int CLEARING_ACCOUNT_OFFSET = 8;

    /**
     * Where {@link #occAccount()} starts, from the entry's start.
     */
    public static final int OCC_ACCOUNT_OFFSET = 12;

    /**
     * Where {@link #custAcct()} starts, from the entry's start.
     */
    public static final int CUST_ACCT_OFFSET = 16;

    /**
     * Where {@link #stockLegMpid()} starts, from the entry's start.
     */
    public static final int STOCK_LEG_MPID_OFFSET = 26;

    /**
     * Where {@link #capacity()} starts, from the entry's start.
     */
    public static final int CAPACITY_OFFSET = 30;

    /**
     * Where {@link #openClose()} starts, from the entry's start.
     */
    public static final int OPEN_CLOSE_OFFSET = 31;

    /**
     * Where {@link #stockCapacity()} starts, from the entry's start.
     */
    public static final int STOCK_CAPACITY_OFFSET = 32;

    private final TextView clearingAccountView = new TextView(4, (byte) ' ', false, true);

    private final TextView custAcctView = new TextView(10, (byte) ' ', false, true);

    private final TextView stockLegMpidView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public TradeSplitsEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Points the entry at the bytes its list holds, before the list steps it from entry to entry.
     *
     * @param buffer the bytes holding the entries
     */
    void attach(DirectBuffer buffer) {
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
    }

    /**
     * Points the entry at the next one its list walks, in the bytes {@link #attach} gave it, without the checks of
     * {@link #wrap(DirectBuffer, int, int)}: the list checked that every entry lies inside the bytes when it was wrapped.
     *
     * @param offset where the entry starts
     */
    void step(int offset) {
        this.offset = offset;
        this.end = offset + BYTE_LENGTH;
    }

    /**
     * Quantity being allocated to the specified clearing configuration
     *
     * @return the value
     */
    public long allocQty() {
        return Codec.getIntBE(buffer, offset + ALLOC_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * CMTA
     *
     * @return the value
     */
    public long cmta() {
        return Codec.getIntBE(buffer, offset + CMTA_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sub-account/MM Identifier at the registered exchange; all four characters will be provided to OCC
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingAccount() {
        return clearingAccountView.wrap(buffer, offset + CLEARING_ACCOUNT_OFFSET);
    }

    /**
     * Sub-account/MM Identifier at the registered exchange; all four characters will be provided to OCC
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingAccountRaw() {
        return (Codec.getIntBE(buffer, offset + CLEARING_ACCOUNT_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * OCC # to use for clearing (give up)
     *
     * @return the value
     */
    public long occAccount() {
        return Codec.getIntBE(buffer, offset + OCC_ACCOUNT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Account on the customer system (pass-through)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView custAcct() {
        return custAcctView.wrap(buffer, offset + CUST_ACCT_OFFSET);
    }

    /**
     * Give-up for the stock leg
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stockLegMpid() {
        return stockLegMpidView.wrap(buffer, offset + STOCK_LEG_MPID_OFFSET);
    }

    /**
     * Give-up for the stock leg
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long stockLegMpidRaw() {
        return (Codec.getIntBE(buffer, offset + STOCK_LEG_MPID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * See Order Capacity Field
     *
     * @return the value, or null when the protocol declares none for {@link #capacityRaw()}
     */
    public Capacity capacity() {
        return Capacity.get(capacityRaw());
    }

    /**
     * See Order Capacity Field
     *
     * @return the value as it was sent
     */
    public char capacityRaw() {
        return (char) (buffer.getByte(offset + CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * O=Open, C=Closed, space=Carry Forward
     *
     * @return the value, or null when the protocol declares none for {@link #openCloseRaw()}
     */
    public OpenClose openClose() {
        return OpenClose.get(openCloseRaw());
    }

    /**
     * O=Open, C=Closed, space=Carry Forward
     *
     * @return the value as it was sent
     */
    public char openCloseRaw() {
        return (char) (buffer.getByte(offset + OPEN_CLOSE_OFFSET) & 0xFF);
    }

    /**
     * P=Principal, A=Agency, R=Riskless Principal, space=Not Applicable
     *
     * @return the value, or null when the protocol declares none for {@link #stockCapacityRaw()}
     */
    public StockCapacity stockCapacity() {
        return StockCapacity.get(stockCapacityRaw());
    }

    /**
     * P=Principal, A=Agency, R=Riskless Principal, space=Not Applicable
     *
     * @return the value as it was sent
     */
    public char stockCapacityRaw() {
        return (char) (buffer.getByte(offset + STOCK_CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("allocQty=").append(allocQty());
        builder.append(", cmta=").append(cmta());
        builder.append(", clearingAccount=").append(clearingAccount());
        builder.append(", occAccount=").append(occAccount());
        builder.append(", custAcct=").append(custAcct());
        builder.append(", stockLegMpid=").append(stockLegMpid());
        Capacity capacity = capacity();
        if (capacity == null) {
            builder.append(", capacity=").append(capacityRaw());
        }
        else {
            builder.append(", capacity=").append(capacity.name());
        }
        OpenClose openClose = openClose();
        if (openClose == null) {
            builder.append(", openClose=").append(openCloseRaw());
        }
        else {
            builder.append(", openClose=").append(openClose.name());
        }
        StockCapacity stockCapacity = stockCapacity();
        if (stockCapacity == null) {
            builder.append(", stockCapacity=").append(stockCapacityRaw());
        }
        else {
            builder.append(", stockCapacity=").append(stockCapacity.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
