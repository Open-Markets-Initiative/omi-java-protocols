package omi.flyweights.pse.pseequities.totalview.itch.v2_3.messages.application;

import omi.flyweights.pse.pseequities.totalview.itch.v2_3.enums.Sign;
import omi.flyweights.pse.pseequities.totalview.itch.v2_3.types.Codec;
import omi.flyweights.pse.pseequities.totalview.itch.v2_3.types.Flyweight;
import omi.flyweights.pse.pseequities.totalview.itch.v2_3.types.Message;
import omi.flyweights.pse.pseequities.totalview.itch.v2_3.types.TextView;

/**
 * Represents the ForeignSharesAvailableMessage message from the TotalView protocol.
 *
 * <p>
 * Foreign Shares Available Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ForeignSharesAvailableMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Foreign Shares Available Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 23;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #productCode()} starts, from the message's start.
     */
    public static final int PRODUCT_CODE_OFFSET = 4;

    /**
     * Where {@link #ownershipRuleId()} starts, from the message's start.
     */
    public static final int OWNERSHIP_RULE_ID_OFFSET = 12;

    /**
     * Where {@link #sign()} starts, from the message's start.
     */
    public static final int SIGN_OFFSET = 14;

    /**
     * Where {@link #foreignSharesAvailable()} starts, from the message's start.
     */
    public static final int FOREIGN_SHARES_AVAILABLE_OFFSET = 15;

    private final TextView productCodeView = new TextView(8, (byte) ' ', false, true);

    private final TextView ownershipRuleIdView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ForeignSharesAvailableMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Nanoseconds since last Time Stamp seconds message.
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The product code for the orderbook.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView productCode() {
        return productCodeView.wrap(buffer, offset + PRODUCT_CODE_OFFSET);
    }

    /**
     * The product code for the orderbook.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long productCodeRaw() {
        return Codec.getLongBE(buffer, offset + PRODUCT_CODE_OFFSET);
    }

    /**
     * Identifier of the foreign ownership rule for which this message applies.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView ownershipRuleId() {
        return ownershipRuleIdView.wrap(buffer, offset + OWNERSHIP_RULE_ID_OFFSET);
    }

    /**
     * Identifier of the foreign ownership rule for which this message applies.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long ownershipRuleIdRaw() {
        return (Codec.getShortBE(buffer, offset + OWNERSHIP_RULE_ID_OFFSET) & 0xFFFFL);
    }

    /**
     * Whether the foreign shares available value is positive or negative.
     *
     * @return the value, or null when the protocol declares none for {@link #signRaw()}
     */
    public Sign sign() {
        return Sign.get(signRaw());
    }

    /**
     * Whether the foreign shares available value is positive or negative.
     *
     * @return the value as it was sent
     */
    public char signRaw() {
        return (char) (buffer.getByte(offset + SIGN_OFFSET) & 0xFF);
    }

    /**
     * The number of shares currently available for foreign ownership.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long foreignSharesAvailable() {
        return Codec.getLongBE(buffer, offset + FOREIGN_SHARES_AVAILABLE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", productCode=").append(productCode());
        builder.append(", ownershipRuleId=").append(ownershipRuleId());
        Sign sign = sign();
        if (sign == null) {
            builder.append(", sign=").append(signRaw());
        }
        else {
            builder.append(", sign=").append(sign.name());
        }
        builder.append(", foreignSharesAvailable=").append(Long.toUnsignedString(foreignSharesAvailable()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
