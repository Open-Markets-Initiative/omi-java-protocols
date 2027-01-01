package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.groups;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.enums.Capacity;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.enums.OpenClose;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.enums.Side;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.types.Codec;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Allocation.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class AllocationEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 77;

    /**
     * Where {@link #side()} starts, from the entry's start.
     */
    public static final int SIDE_OFFSET = 0;

    /**
     * Where {@link #allocQty()} starts, from the entry's start.
     */
    public static final int ALLOC_QTY_OFFSET = 1;

    /**
     * Where {@link #clOrdId()} starts, from the entry's start.
     */
    public static final int CL_ORD_ID_OFFSET = 5;

    /**
     * Where {@link #capacity()} starts, from the entry's start.
     */
    public static final int CAPACITY_OFFSET = 25;

    /**
     * Where {@link #openClose()} starts, from the entry's start.
     */
    public static final int OPEN_CLOSE_OFFSET = 26;

    /**
     * Where {@link #giveUpFirmId()} starts, from the entry's start.
     */
    public static final int GIVE_UP_FIRM_ID_OFFSET = 27;

    /**
     * Where {@link #account()} starts, from the entry's start.
     */
    public static final int ACCOUNT_OFFSET = 31;

    /**
     * Where {@link #cmtaNumber()} starts, from the entry's start.
     */
    public static final int CMTA_NUMBER_OFFSET = 47;

    /**
     * Where {@link #clearingAccount()} starts, from the entry's start.
     */
    public static final int CLEARING_ACCOUNT_OFFSET = 51;

    /**
     * Where {@link #clearingOptionalData()} starts, from the entry's start.
     */
    public static final int CLEARING_OPTIONAL_DATA_OFFSET = 55;

    /**
     * Where {@link #frequentTraderId()} starts, from the entry's start.
     */
    public static final int FREQUENT_TRADER_ID_OFFSET = 71;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView giveUpFirmIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView accountView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView clearingAccountView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingOptionalDataView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView frequentTraderIdView = new TextView(6, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public AllocationEntry() {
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
     * Side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Number of contracts for this party
     *
     * @return the value
     */
    public long allocQty() {
        return Codec.getIntLE(buffer, offset + ALLOC_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * ID chosen by the client
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * The capacity of the order
     *
     * @return the value, or null when the protocol declares none for {@link #capacityRaw()}
     */
    public Capacity capacity() {
        return Capacity.get(capacityRaw());
    }

    /**
     * The capacity of the order
     *
     * @return the value as it was sent
     */
    public char capacityRaw() {
        return (char) (buffer.getByte(offset + CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Indicates status of member position in the option
     *
     * @return the value, or null when the protocol declares none for {@link #openCloseRaw()}
     */
    public OpenClose openClose() {
        return OpenClose.get(openCloseRaw());
    }

    /**
     * Indicates status of member position in the option
     *
     * @return the value as it was sent
     */
    public char openCloseRaw() {
        return (char) (buffer.getByte(offset + OPEN_CLOSE_OFFSET) & 0xFF);
    }

    /**
     * For the Agency Side, this field must equal the value of ClearingFirm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView giveUpFirmId() {
        return giveUpFirmIdView.wrap(buffer, offset + GIVE_UP_FIRM_ID_OFFSET);
    }

    /**
     * For the Agency Side, this field must equal the value of ClearingFirm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long giveUpFirmIdRaw() {
        return (Codec.getIntBE(buffer, offset + GIVE_UP_FIRM_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Reflected back on execution reports associated with this order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView account() {
        return accountView.wrap(buffer, offset + ACCOUNT_OFFSET);
    }

    /**
     * CMTA Number of the firm that will clear the trade
     *
     * @return the value
     */
    public long cmtaNumber() {
        return Codec.getIntLE(buffer, offset + CMTA_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Corresponds to OnBehalfOfSubID (116) and ClearingAccount (440) in
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingAccount() {
        return clearingAccountView.wrap(buffer, offset + CLEARING_ACCOUNT_OFFSET);
    }

    /**
     * Corresponds to OnBehalfOfSubID (116) and ClearingAccount (440) in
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
     * Clearing optional data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingOptionalData() {
        return clearingOptionalDataView.wrap(buffer, offset + CLEARING_OPTIONAL_DATA_OFFSET);
    }

    /**
     * Identifies the frequent trader program in which the order is participating
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView frequentTraderId() {
        return frequentTraderIdView.wrap(buffer, offset + FREQUENT_TRADER_ID_OFFSET);
    }

    /**
     * Identifies the frequent trader program in which the order is participating
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long frequentTraderIdRaw() {
        return Codec.getUnsigned6BE(buffer, offset + FREQUENT_TRADER_ID_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        Side side = side();
        if (side == null) {
            builder.append("side=").append(sideRaw());
        }
        else {
            builder.append("side=").append(side.name());
        }
        builder.append(", allocQty=").append(allocQty());
        builder.append(", clOrdId=").append(clOrdId());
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
        builder.append(", giveUpFirmId=").append(giveUpFirmId());
        builder.append(", account=").append(account());
        builder.append(", cmtaNumber=").append(cmtaNumber());
        builder.append(", clearingAccount=").append(clearingAccount());
        builder.append(", clearingOptionalData=").append(clearingOptionalData());
        builder.append(", frequentTraderId=").append(frequentTraderId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
