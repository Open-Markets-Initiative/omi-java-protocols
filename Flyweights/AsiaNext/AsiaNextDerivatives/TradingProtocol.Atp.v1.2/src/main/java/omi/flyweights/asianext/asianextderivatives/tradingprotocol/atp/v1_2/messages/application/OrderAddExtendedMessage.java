package omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application;

import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.enums.OrderCapacity;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.enums.OrderType;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.enums.ShortCode1;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.enums.ShortCode2;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.enums.ShortCode3;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.enums.Side;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.enums.TimeInForce;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.types.Codec;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.types.Flyweight;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.types.Message;

/**
 * Represents the OrderAddExtendedMessage message from the TradingProtocol protocol.
 *
 * <p>
 * The Order Add Extended message is sent by the trading Member to enter an order for a particular security with additional attributes.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderAddExtendedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Add Extended Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 71;

    /**
     * Where {@link #securityIdLong()} starts, from the message's start.
     */
    public static final int SECURITY_ID_LONG_OFFSET = 0;

    /**
     * Where {@link #orderType()} starts, from the message's start.
     */
    public static final int ORDER_TYPE_OFFSET = 4;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 5;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 6;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 7;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 11;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 5;

    /**
     * Where {@link #orderCapacity()} starts, from the message's start.
     */
    public static final int ORDER_CAPACITY_OFFSET = 19;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 20;

    /**
     * Where {@link #userTag()} starts, from the message's start.
     */
    public static final int USER_TAG_OFFSET = 22;

    /**
     * Where {@link #flags()} starts, from the message's start.
     */
    public static final int FLAGS_OFFSET = 30;

    /**
     * Where {@link #tableSelect1()} starts, from the message's start.
     */
    public static final int TABLE_SELECT_1_OFFSET = 31;

    /**
     * Where {@link #shortCode1()} starts, from the message's start.
     */
    public static final int SHORT_CODE_1_OFFSET = 32;

    /**
     * Where {@link #tableSelect2()} starts, from the message's start.
     */
    public static final int TABLE_SELECT_2_OFFSET = 36;

    /**
     * Where {@link #shortCode2()} starts, from the message's start.
     */
    public static final int SHORT_CODE_2_OFFSET = 37;

    /**
     * Where {@link #tableSelect3()} starts, from the message's start.
     */
    public static final int TABLE_SELECT_3_OFFSET = 41;

    /**
     * Where {@link #shortCode3()} starts, from the message's start.
     */
    public static final int SHORT_CODE_3_OFFSET = 42;

    /**
     * Where {@link #displayQuantity()} starts, from the message's start.
     */
    public static final int DISPLAY_QUANTITY_OFFSET = 46;

    /**
     * Where {@link #minQty()} starts, from the message's start.
     */
    public static final int MIN_QTY_OFFSET = 50;

    /**
     * Where {@link #extendedOrderFlags()} starts, from the message's start.
     */
    public static final int EXTENDED_ORDER_FLAGS_OFFSET = 54;

    /**
     * Where {@link #expireTime()} starts, from the message's start.
     */
    public static final int EXPIRE_TIME_OFFSET = 55;

    /**
     * Where {@link #rfqSessionId()} starts, from the message's start.
     */
    public static final int RFQ_SESSION_ID_OFFSET = 63;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderAddExtendedMessage() {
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
     * Numeric security identifier
     *
     * @return the value
     */
    public long securityIdLong() {
        return Codec.getIntLE(buffer, offset + SECURITY_ID_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Order type
     *
     * @return the value, or null when the protocol declares none for {@link #orderTypeRaw()}
     */
    public OrderType orderType() {
        return OrderType.get(orderTypeRaw());
    }

    /**
     * Order type
     *
     * @return the value as it was sent
     */
    public short orderTypeRaw() {
        return (short) (buffer.getByte(offset + ORDER_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Time in force
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * Time in force
     *
     * @return the value as it was sent
     */
    public short timeInForceRaw() {
        return (short) (buffer.getByte(offset + TIME_IN_FORCE_OFFSET) & 0xFF);
    }

    /**
     * 1 = Buy Order, 2 = Sell Order
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * 1 = Buy Order, 2 = Sell Order
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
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
     * Limit price of the order
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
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
     * Clearing account identifier. 2 or above = ID for an agreed Client Account code. Account value assigned by AsiaNext is mandatory
     *
     * @return the value
     */
    public int account() {
        return Codec.getShortLE(buffer, offset + ACCOUNT_OFFSET) & 0xFFFF;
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
     * Reserved
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte extendedOrderFlags() {
        return buffer.getByte(offset + EXTENDED_ORDER_FLAGS_OFFSET);
    }

    /**
     * Reserved
     *
     * @return bits 0 through 7 of {@link #extendedOrderFlags()}
     */
    public int extendedOrderFlagsUnused() {
        return (int) (extendedOrderFlags() & 0xFFL);
    }

    /**
     * Expire date/time for Good Till Date orders. Mandatory if timeInForce = 4. If not applicable, value must be set to 0
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long expireTime() {
        return Codec.getLongLE(buffer, offset + EXPIRE_TIME_OFFSET);
    }

    /**
     * ID of RFQ Session
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long rfqSessionId() {
        return Codec.getLongLE(buffer, offset + RFQ_SESSION_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityIdLong=").append(securityIdLong());
        OrderType orderType = orderType();
        if (orderType == null) {
            builder.append(", orderType=").append(orderTypeRaw());
        }
        else {
            builder.append(", orderType=").append(orderType.name());
        }
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", quantity=").append(quantity());
        builder.append(", price=").append(Long.toUnsignedString(price()));
        OrderCapacity orderCapacity = orderCapacity();
        if (orderCapacity == null) {
            builder.append(", orderCapacity=").append(orderCapacityRaw());
        }
        else {
            builder.append(", orderCapacity=").append(orderCapacity.name());
        }
        builder.append(", account=").append(account());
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
        builder.append(", displayQuantity=").append(displayQuantity());
        builder.append(", minQty=").append(minQty());
        builder.append(", extendedOrderFlags=").append(extendedOrderFlags());
        builder.append(", expireTime=").append(Long.toUnsignedString(expireTime()));
        builder.append(", rfqSessionId=").append(Long.toUnsignedString(rfqSessionId()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
