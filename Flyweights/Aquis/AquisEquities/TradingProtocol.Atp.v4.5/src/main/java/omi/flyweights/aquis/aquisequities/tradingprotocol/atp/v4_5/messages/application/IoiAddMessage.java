package omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_5.messages.application;

import omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_5.enums.IoiOrderType;
import omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_5.enums.OptimXUniverse;
import omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_5.enums.OrderCapacity;
import omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_5.enums.ShortCode1;
import omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_5.enums.ShortCode2;
import omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_5.enums.ShortCode3;
import omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_5.enums.TimeInForce;
import omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_5.types.Codec;
import omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_5.types.Flyweight;
import omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_5.types.Message;
import omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_5.types.TextView;

/**
 * Represents the IoiAddMessage message from the TradingProtocol protocol.
 *
 * <p>
 * IOI to send a conditional into the AMP or AVM. Expect a response using Order Add Response Message. IOIs can be cancelled and modified using Order Modify and Order Cancel.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IoiAddMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Ioi Add Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 99;

    /**
     * Where {@link #securityIdShort()} starts, from the message's start.
     */
    public static final int SECURITY_ID_SHORT_OFFSET = 0;

    /**
     * Where {@link #ioiOrderType()} starts, from the message's start.
     */
    public static final int IOI_ORDER_TYPE_OFFSET = 2;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 3;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 4;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 5;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 9;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 5;

    /**
     * Where {@link #orderCapacity()} starts, from the message's start.
     */
    public static final int ORDER_CAPACITY_OFFSET = 17;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 18;

    /**
     * Where {@link #userTag()} starts, from the message's start.
     */
    public static final int USER_TAG_OFFSET = 19;

    /**
     * Where {@link #flags()} starts, from the message's start.
     */
    public static final int FLAGS_OFFSET = 27;

    /**
     * Where {@link #tableSelect1()} starts, from the message's start.
     */
    public static final int TABLE_SELECT_1_OFFSET = 28;

    /**
     * Where {@link #shortCode1()} starts, from the message's start.
     */
    public static final int SHORT_CODE_1_OFFSET = 29;

    /**
     * Where {@link #tableSelect2()} starts, from the message's start.
     */
    public static final int TABLE_SELECT_2_OFFSET = 33;

    /**
     * Where {@link #shortCode2()} starts, from the message's start.
     */
    public static final int SHORT_CODE_2_OFFSET = 34;

    /**
     * Where {@link #tableSelect3()} starts, from the message's start.
     */
    public static final int TABLE_SELECT_3_OFFSET = 38;

    /**
     * Where {@link #shortCode3()} starts, from the message's start.
     */
    public static final int SHORT_CODE_3_OFFSET = 39;

    /**
     * Where {@link #minQty()} starts, from the message's start.
     */
    public static final int MIN_QTY_OFFSET = 43;

    /**
     * Where {@link #ioiExtendedFlags()} starts, from the message's start.
     */
    public static final int IOI_EXTENDED_FLAGS_OFFSET = 47;

    /**
     * Where {@link #optimXUniverse()} starts, from the message's start.
     */
    public static final int OPTIM_X_UNIVERSE_OFFSET = 48;

    /**
     * Where {@link #blotterBlacklist()} starts, from the message's start.
     */
    public static final int BLOTTER_BLACKLIST_OFFSET = 49;

    private final TextView blotterBlacklistView = new TextView(50, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public IoiAddMessage() {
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
    public int securityIdShort() {
        return Codec.getShortLE(buffer, offset + SECURITY_ID_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * IOI order type
     *
     * @return the value, or null when the protocol declares none for {@link #ioiOrderTypeRaw()}
     */
    public IoiOrderType ioiOrderType() {
        return IoiOrderType.get(ioiOrderTypeRaw());
    }

    /**
     * IOI order type
     *
     * @return the value as it was sent
     */
    public short ioiOrderTypeRaw() {
        return (short) (buffer.getByte(offset + IOI_ORDER_TYPE_OFFSET) & 0xFF);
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
     * Side of the order
     *
     * @return the value
     */
    public short side() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Number of shares
     *
     * @return the value
     */
    public long quantity() {
        return Codec.getIntLE(buffer, offset + QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price of the order or trade
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Order capacity
     *
     * @return the value, or null when the protocol declares none for {@link #orderCapacityRaw()}
     */
    public OrderCapacity orderCapacity() {
        return OrderCapacity.get(orderCapacityRaw());
    }

    /**
     * Order capacity
     *
     * @return the value as it was sent
     */
    public short orderCapacityRaw() {
        return (short) (buffer.getByte(offset + ORDER_CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Clearing account identifier
     *
     * @return the value
     */
    public short account() {
        return (short) (buffer.getByte(offset + ACCOUNT_OFFSET) & 0xFF);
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
     * Whether the order relates to liquidity provision activity
     *
     * @return bit 0 of {@link #flags()}
     */
    public boolean flagsLiqProv() {
        return (flags() & 1L) != 0L;
    }

    /**
     * Whether the order was generated by an algorithm
     *
     * @return bit 1 of {@link #flags()}
     */
    public boolean flagsAlgoTradeFlag() {
        return ((flags() >>> 1) & 1L) != 0L;
    }

    /**
     * Whether the order originates from a Direct Electronic Access Client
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
     * Party role qualifier and role for party 1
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
     * Short code for party 1, as qualified by tableSelect1
     *
     * @return the value, or null when the protocol declares none for {@link #shortCode1Raw()}
     */
    public ShortCode1 shortCode1() {
        return ShortCode1.get(shortCode1Raw());
    }

    /**
     * Short code for party 1, as qualified by tableSelect1
     *
     * @return the value as it was sent
     */
    public long shortCode1Raw() {
        return Codec.getIntLE(buffer, offset + SHORT_CODE_1_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Party role qualifier and role for party 2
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
     * Short code for party 2, as qualified by tableSelect2
     *
     * @return the value, or null when the protocol declares none for {@link #shortCode2Raw()}
     */
    public ShortCode2 shortCode2() {
        return ShortCode2.get(shortCode2Raw());
    }

    /**
     * Short code for party 2, as qualified by tableSelect2
     *
     * @return the value as it was sent
     */
    public long shortCode2Raw() {
        return Codec.getIntLE(buffer, offset + SHORT_CODE_2_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Party role qualifier and role for party 3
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
     * Short code for party 3, as qualified by tableSelect3
     *
     * @return the value, or null when the protocol declares none for {@link #shortCode3Raw()}
     */
    public ShortCode3 shortCode3() {
        return ShortCode3.get(shortCode3Raw());
    }

    /**
     * Short code for party 3, as qualified by tableSelect3
     *
     * @return the value as it was sent
     */
    public long shortCode3Raw() {
        return Codec.getIntLE(buffer, offset + SHORT_CODE_3_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Minimum quantity (shares) of an order to be executed
     *
     * @return the value
     */
    public long minQty() {
        return Codec.getIntLE(buffer, offset + MIN_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * IOI extended order flags
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte ioiExtendedFlags() {
        return buffer.getByte(offset + IOI_EXTENDED_FLAGS_OFFSET);
    }

    /**
     * Self-trade prevention
     *
     * @return bit 0 of {@link #ioiExtendedFlags()}
     */
    public boolean ioiExtendedFlagsStpEnable() {
        return (ioiExtendedFlags() & 1L) != 0L;
    }

    /**
     * Restricts the order to LIS executions
     *
     * @return bit 1 of {@link #ioiExtendedFlags()}
     */
    public boolean ioiExtendedFlagsLisOnly() {
        return ((ioiExtendedFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bits 2 through 7 of {@link #ioiExtendedFlags()}
     */
    public int ioiExtendedFlagsUnused() {
        return (int) ((ioiExtendedFlags() >>> 2) & 0x3FL);
    }

    /**
     * OptimX universe visibility
     *
     * @return the value, or null when the protocol declares none for {@link #optimXUniverseRaw()}
     */
    public OptimXUniverse optimXUniverse() {
        return OptimXUniverse.get(optimXUniverseRaw());
    }

    /**
     * OptimX universe visibility
     *
     * @return the value as it was sent
     */
    public short optimXUniverseRaw() {
        return (short) (buffer.getByte(offset + OPTIM_X_UNIVERSE_OFFSET) & 0xFF);
    }

    /**
     * 50 byte blacklist as agreed with OptimX. *OptimX will not be enabled until further notice*
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView blotterBlacklist() {
        return blotterBlacklistView.wrap(buffer, offset + BLOTTER_BLACKLIST_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityIdShort=").append(securityIdShort());
        IoiOrderType ioiOrderType = ioiOrderType();
        if (ioiOrderType == null) {
            builder.append(", ioiOrderType=").append(ioiOrderTypeRaw());
        }
        else {
            builder.append(", ioiOrderType=").append(ioiOrderType.name());
        }
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        builder.append(", side=").append(side());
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
        builder.append(", minQty=").append(minQty());
        builder.append(", ioiExtendedFlags=").append(ioiExtendedFlags());
        OptimXUniverse optimXUniverse = optimXUniverse();
        if (optimXUniverse == null) {
            builder.append(", optimXUniverse=").append(optimXUniverseRaw());
        }
        else {
            builder.append(", optimXUniverse=").append(optimXUniverse.name());
        }
        builder.append(", blotterBlacklist=").append(blotterBlacklist());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
