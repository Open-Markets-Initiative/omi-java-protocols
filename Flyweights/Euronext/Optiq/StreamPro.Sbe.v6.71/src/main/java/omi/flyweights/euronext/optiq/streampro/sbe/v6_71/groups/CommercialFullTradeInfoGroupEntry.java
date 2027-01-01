package omi.flyweights.euronext.optiq.streampro.sbe.v6_71.groups;

import omi.flyweights.euronext.optiq.streampro.sbe.v6_71.enums.AccountType;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_71.enums.OrderSide;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_71.types.Codec;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_71.types.Flyweight;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_71.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Commercial Full Trade Info Group.
 *
 * <p>
 * CommercialFullTradeInfo
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class CommercialFullTradeInfoGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 10;

    /**
     * Where {@link #firmId()} starts, from the entry's start.
     */
    public static final int FIRM_ID_OFFSET = 0;

    /**
     * Where {@link #accountType()} starts, from the entry's start.
     */
    public static final int ACCOUNT_TYPE_OFFSET = 8;

    /**
     * Where {@link #orderSide()} starts, from the entry's start.
     */
    public static final int ORDER_SIDE_OFFSET = 9;

    private final TextView firmIdView = new TextView(8, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public CommercialFullTradeInfoGroupEntry() {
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
     * irrelevant
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firmId() {
        return firmIdView.wrap(buffer, offset + FIRM_ID_OFFSET);
    }

    /**
     * irrelevant
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long firmIdRaw() {
        return Codec.getLongBE(buffer, offset + FIRM_ID_OFFSET);
    }

    /**
     * irrelevant
     *
     * @return the value, or null when the protocol declares none for {@link #accountTypeRaw()}
     */
    public AccountType accountType() {
        return AccountType.get(accountTypeRaw());
    }

    /**
     * irrelevant
     *
     * @return the value as it was sent
     */
    public short accountTypeRaw() {
        return (short) (buffer.getByte(offset + ACCOUNT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * irrelevant
     *
     * @return the value, or null when the protocol declares none for {@link #orderSideRaw()}
     */
    public OrderSide orderSide() {
        return OrderSide.get(orderSideRaw());
    }

    /**
     * irrelevant
     *
     * @return the value as it was sent
     */
    public short orderSideRaw() {
        return (short) (buffer.getByte(offset + ORDER_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("firmId=").append(firmId());
        AccountType accountType = accountType();
        if (accountType == null) {
            builder.append(", accountType=").append(accountTypeRaw());
        }
        else {
            builder.append(", accountType=").append(accountType.name());
        }
        OrderSide orderSide = orderSide();
        if (orderSide == null) {
            builder.append(", orderSide=").append(orderSideRaw());
        }
        else {
            builder.append(", orderSide=").append(orderSide.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
