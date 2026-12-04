package omi.flyweights.ltse.ltseequities.memoirtopofbook.sbe.v2_0_a.messages.application;

import omi.flyweights.ltse.ltseequities.memoirtopofbook.sbe.v2_0_a.enums.ShortSaleRestriction;
import omi.flyweights.ltse.ltseequities.memoirtopofbook.sbe.v2_0_a.types.Codec;
import omi.flyweights.ltse.ltseequities.memoirtopofbook.sbe.v2_0_a.types.Flyweight;
import omi.flyweights.ltse.ltseequities.memoirtopofbook.sbe.v2_0_a.types.Message;

/**
 * Represents the RegShoRestrictionMessage message from the MemoirTopOfBook protocol.
 *
 * <p>
 * RegSHORestrictionMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RegShoRestrictionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Reg Sho Restriction Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 11;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 8;

    /**
     * Where {@link #shortSaleRestriction()} starts, from the message's start.
     */
    public static final int SHORT_SALE_RESTRICTION_OFFSET = 10;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RegShoRestrictionMessage() {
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
     * Timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * SecurityID
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getShortBE(buffer, offset + SECURITY_ID_OFFSET) & 0xFFFF;
    }

    /**
     * ShortSaleRestriction
     *
     * @return the value, or null when the protocol declares none for {@link #shortSaleRestrictionRaw()}
     */
    public ShortSaleRestriction shortSaleRestriction() {
        return ShortSaleRestriction.get(shortSaleRestrictionRaw());
    }

    /**
     * ShortSaleRestriction
     *
     * @return the value as it was sent
     */
    public short shortSaleRestrictionRaw() {
        return (short) (buffer.getByte(offset + SHORT_SALE_RESTRICTION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", securityId=").append(securityId());
        ShortSaleRestriction shortSaleRestriction = shortSaleRestriction();
        if (shortSaleRestriction == null) {
            builder.append(", shortSaleRestriction=").append(shortSaleRestrictionRaw());
        }
        else {
            builder.append(", shortSaleRestriction=").append(shortSaleRestriction.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
