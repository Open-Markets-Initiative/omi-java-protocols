package omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application;

import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.enums.OrderCapacity;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.enums.ShortCode1;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.enums.ShortCode2;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.enums.ShortCode3;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.types.Codec;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.types.Flyweight;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.types.Message;

/**
 * Represents the OrderModifyExtendedMessage message from the TradingProtocol protocol.
 *
 * <p>
 * The Order Modify Extended message is sent when a user wants to modify an open Order Add Extended.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderModifyExtendedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Modify Extended Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 61;

    /**
     * Where {@link #orderRef()} starts, from the message's start.
     */
    public static final int ORDER_REF_OFFSET = 0;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 8;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 5;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 16;

    /**
     * Where {@link #userTag()} starts, from the message's start.
     */
    public static final int USER_TAG_OFFSET = 20;

    /**
     * Where {@link #flags()} starts, from the message's start.
     */
    public static final int FLAGS_OFFSET = 28;

    /**
     * Where {@link #tableSelect1()} starts, from the message's start.
     */
    public static final int TABLE_SELECT_1_OFFSET = 29;

    /**
     * Where {@link #shortCode1()} starts, from the message's start.
     */
    public static final int SHORT_CODE_1_OFFSET = 30;

    /**
     * Where {@link #tableSelect2()} starts, from the message's start.
     */
    public static final int TABLE_SELECT_2_OFFSET = 34;

    /**
     * Where {@link #shortCode2()} starts, from the message's start.
     */
    public static final int SHORT_CODE_2_OFFSET = 35;

    /**
     * Where {@link #tableSelect3()} starts, from the message's start.
     */
    public static final int TABLE_SELECT_3_OFFSET = 39;

    /**
     * Where {@link #shortCode3()} starts, from the message's start.
     */
    public static final int SHORT_CODE_3_OFFSET = 40;

    /**
     * Where {@link #orderCapacity()} starts, from the message's start.
     */
    public static final int ORDER_CAPACITY_OFFSET = 44;

    /**
     * Where {@link #displayQuantity()} starts, from the message's start.
     */
    public static final int DISPLAY_QUANTITY_OFFSET = 45;

    /**
     * Where {@link #minQty()} starts, from the message's start.
     */
    public static final int MIN_QTY_OFFSET = 49;

    /**
     * Where {@link #expireTime()} starts, from the message's start.
     */
    public static final int EXPIRE_TIME_OFFSET = 53;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderModifyExtendedMessage() {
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
     * Order reference number
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderRef() {
        return Codec.getLongLE(buffer, offset + ORDER_REF_OFFSET);
    }

    /**
     * Limit price of the order
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Number of contracts
     *
     * @return the value
     */
    public long quantity() {
        return Codec.getIntLE(buffer, offset + QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Free form tag assigned by trading Member
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long userTag() {
        return Codec.getLongLE(buffer, offset + USER_TAG_OFFSET);
    }

    /**
     * Order flags
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte flags() {
        return buffer.getByte(offset + FLAGS_OFFSET);
    }

    /**
     * Whether the order relates to liquidity provision activity 0 = No 1 = Yes
     *
     * @return bit 0 of {@link #flags()}
     */
    public boolean flagsLiqProv() {
        return (flags() & 1L) != 0L;
    }

    /**
     * Whether the order was generated by an algorithm 0 = No 1 = Yes
     *
     * @return bit 1 of {@link #flags()}
     */
    public boolean flagsAlgoTradeFlag() {
        return ((flags() >>> 1) & 1L) != 0L;
    }

    /**
     * Whether the order originates from a Direct Electronic Access Client 0 = No 1 = Yes
     *
     * @return bit 2 of {@link #flags()}
     */
    public boolean flagsDeaFlag() {
        return ((flags() >>> 2) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bits 3 through 7 of {@link #flags()}
     */
    public int flagsUnused() {
        return (int) ((flags() >>> 3) & 0x1FL);
    }

    /**
     * Party role qualifier and role
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte tableSelect1() {
        return buffer.getByte(offset + TABLE_SELECT_1_OFFSET);
    }

    /**
     * Party role
     *
     * @return bits 0 through 3 of {@link #tableSelect1()}
     */
    public int tableSelect1PartyRole() {
        return (int) (tableSelect1() & 0xFL);
    }

    /**
     * Party role qualifier
     *
     * @return bits 4 through 7 of {@link #tableSelect1()}
     */
    public int tableSelect1PartyRoleQualifier() {
        return (int) ((tableSelect1() >>> 4) & 0xFL);
    }

    /**
     * Short Code (as qualified by previous field)
     *
     * @return the value, or null when the protocol declares none for {@link #shortCode1Raw()}
     */
    public ShortCode1 shortCode1() {
        return ShortCode1.get(shortCode1Raw());
    }

    /**
     * Short Code (as qualified by previous field)
     *
     * @return the value as it was sent
     */
    public long shortCode1Raw() {
        return Codec.getIntLE(buffer, offset + SHORT_CODE_1_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Party role qualifier and role
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte tableSelect2() {
        return buffer.getByte(offset + TABLE_SELECT_2_OFFSET);
    }

    /**
     * Party role
     *
     * @return bits 0 through 3 of {@link #tableSelect2()}
     */
    public int tableSelect2PartyRole() {
        return (int) (tableSelect2() & 0xFL);
    }

    /**
     * Party role qualifier
     *
     * @return bits 4 through 7 of {@link #tableSelect2()}
     */
    public int tableSelect2PartyRoleQualifier() {
        return (int) ((tableSelect2() >>> 4) & 0xFL);
    }

    /**
     * Short Code (as qualified by previous field)
     *
     * @return the value, or null when the protocol declares none for {@link #shortCode2Raw()}
     */
    public ShortCode2 shortCode2() {
        return ShortCode2.get(shortCode2Raw());
    }

    /**
     * Short Code (as qualified by previous field)
     *
     * @return the value as it was sent
     */
    public long shortCode2Raw() {
        return Codec.getIntLE(buffer, offset + SHORT_CODE_2_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Party role qualifier and role
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte tableSelect3() {
        return buffer.getByte(offset + TABLE_SELECT_3_OFFSET);
    }

    /**
     * Party role
     *
     * @return bits 0 through 3 of {@link #tableSelect3()}
     */
    public int tableSelect3PartyRole() {
        return (int) (tableSelect3() & 0xFL);
    }

    /**
     * Party role qualifier
     *
     * @return bits 4 through 7 of {@link #tableSelect3()}
     */
    public int tableSelect3PartyRoleQualifier() {
        return (int) ((tableSelect3() >>> 4) & 0xFL);
    }

    /**
     * Short Code (as qualified by previous field)
     *
     * @return the value, or null when the protocol declares none for {@link #shortCode3Raw()}
     */
    public ShortCode3 shortCode3() {
        return ShortCode3.get(shortCode3Raw());
    }

    /**
     * Short Code (as qualified by previous field)
     *
     * @return the value as it was sent
     */
    public long shortCode3Raw() {
        return Codec.getIntLE(buffer, offset + SHORT_CODE_3_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * 1 = AOTC (A), 2 = DEAL (P), 3 = MTCH (R)
     *
     * @return the value, or null when the protocol declares none for {@link #orderCapacityRaw()}
     */
    public OrderCapacity orderCapacity() {
        return OrderCapacity.get(orderCapacityRaw());
    }

    /**
     * 1 = AOTC (A), 2 = DEAL (P), 3 = MTCH (R)
     *
     * @return the value as it was sent
     */
    public short orderCapacityRaw() {
        return (short) (buffer.getByte(offset + ORDER_CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Value must be set to 0
     *
     * @return the value
     */
    public long displayQuantity() {
        return Codec.getIntLE(buffer, offset + DISPLAY_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Value must be set to 0
     *
     * @return the value
     */
    public long minQty() {
        return Codec.getIntLE(buffer, offset + MIN_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Expire date/time for Good Till Date orders. Mandatory if timeInForce = 4. If not applicable, value must be set to 0
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long expireTime() {
        return Codec.getLongLE(buffer, offset + EXPIRE_TIME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderRef=").append(Long.toUnsignedString(orderRef()));
        builder.append(", price=").append(Long.toUnsignedString(price()));
        builder.append(", quantity=").append(quantity());
        builder.append(", userTag=").append(Long.toUnsignedString(userTag()));
        builder.append(", flags=").append(flags());
        builder.append(", tableSelect1=").append(tableSelect1());
        ShortCode1 shortCode1 = shortCode1();
        if (shortCode1 == null) {
            builder.append(", shortCode1=").append(shortCode1Raw());
        }
        else {
            builder.append(", shortCode1=").append(shortCode1.name());
        }
        builder.append(", tableSelect2=").append(tableSelect2());
        ShortCode2 shortCode2 = shortCode2();
        if (shortCode2 == null) {
            builder.append(", shortCode2=").append(shortCode2Raw());
        }
        else {
            builder.append(", shortCode2=").append(shortCode2.name());
        }
        builder.append(", tableSelect3=").append(tableSelect3());
        ShortCode3 shortCode3 = shortCode3();
        if (shortCode3 == null) {
            builder.append(", shortCode3=").append(shortCode3Raw());
        }
        else {
            builder.append(", shortCode3=").append(shortCode3.name());
        }
        OrderCapacity orderCapacity = orderCapacity();
        if (orderCapacity == null) {
            builder.append(", orderCapacity=").append(orderCapacityRaw());
        }
        else {
            builder.append(", orderCapacity=").append(orderCapacity.name());
        }
        builder.append(", displayQuantity=").append(displayQuantity());
        builder.append(", minQty=").append(minQty());
        builder.append(", expireTime=").append(Long.toUnsignedString(expireTime()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
