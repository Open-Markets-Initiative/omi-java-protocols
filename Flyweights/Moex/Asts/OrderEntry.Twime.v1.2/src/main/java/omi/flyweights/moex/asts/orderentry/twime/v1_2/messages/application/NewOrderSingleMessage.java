package omi.flyweights.moex.asts.orderentry.twime.v1_2.messages.application;

import omi.flyweights.moex.asts.orderentry.twime.v1_2.enums.ComplianceId;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.enums.LiquidityType;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.enums.MaxPriceLevels;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.enums.OrdType;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.enums.OrderRestrictionOptional;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.enums.Side;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.enums.TimeInForceOptional;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.enums.TradeThruTime;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.types.Codec;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.types.Flyweight;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.types.Message;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.types.TextView;

/**
 * Represents the NewOrderSingleMessage message from the OrderEntry protocol.
 *
 * <p>
 * NewOrderSingleMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewOrderSingleMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Order Single Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 136;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 0;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 8;

    /**
     * Where {@link #effectiveTime()} starts, from the message's start.
     */
    public static final int EFFECTIVE_TIME_OFFSET = 16;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 24;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 9;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 32;

    /**
     * Where {@link #maxFloor()} starts, from the message's start.
     */
    public static final int MAX_FLOOR_OFFSET = 40;

    /**
     * Where {@link #cashOrderQty()} starts, from the message's start.
     */
    public static final int CASH_ORDER_QTY_OFFSET = 48;

    /**
     * The decimal places of {@link #cashOrderQty()}: its raw integer is the value times ten to this power.
     */
    public static final int CASH_ORDER_QTY_DECIMALS = 2;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 56;

    /**
     * Where {@link #ordType()} starts, from the message's start.
     */
    public static final int ORD_TYPE_OFFSET = 57;

    /**
     * Where {@link #maxPriceLevels()} starts, from the message's start.
     */
    public static final int MAX_PRICE_LEVELS_OFFSET = 58;

    /**
     * Where {@link #timeInForceOptional()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OPTIONAL_OFFSET = 59;

    /**
     * Where {@link #orderRestrictionOptional()} starts, from the message's start.
     */
    public static final int ORDER_RESTRICTION_OPTIONAL_OFFSET = 60;

    /**
     * Where {@link #tradeThruTime()} starts, from the message's start.
     */
    public static final int TRADE_THRU_TIME_OFFSET = 61;

    /**
     * Where {@link #liquidityType()} starts, from the message's start.
     */
    public static final int LIQUIDITY_TYPE_OFFSET = 62;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 63;

    /**
     * Where {@link #secondaryClOrdId()} starts, from the message's start.
     */
    public static final int SECONDARY_CL_ORD_ID_OFFSET = 75;

    /**
     * Where {@link #clientCode()} starts, from the message's start.
     */
    public static final int CLIENT_CODE_OFFSET = 87;

    /**
     * Where {@link #board()} starts, from the message's start.
     */
    public static final int BOARD_OFFSET = 99;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 103;

    /**
     * Where {@link #brokerRef()} starts, from the message's start.
     */
    public static final int BROKER_REF_OFFSET = 115;

    /**
     * Where {@link #complianceId()} starts, from the message's start.
     */
    public static final int COMPLIANCE_ID_OFFSET = 135;

    private final TextView accountView = new TextView(12, (byte) ' ', false, true);

    private final TextView secondaryClOrdIdView = new TextView(12, (byte) ' ', false, true);

    private final TextView clientCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView boardView = new TextView(4, (byte) ' ', false, true);

    private final TextView symbolView = new TextView(12, (byte) ' ', false, true);

    private final TextView brokerRefView = new TextView(20, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewOrderSingleMessage() {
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
     * SendingTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * ClOrdID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * EffectiveTime
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long effectiveTime() {
        return Codec.getLongLE(buffer, offset + EFFECTIVE_TIME_OFFSET);
    }

    /**
     * Price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * OrderQty
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderQty() {
        return Codec.getLongLE(buffer, offset + ORDER_QTY_OFFSET);
    }

    /**
     * MaxFloor
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long maxFloor() {
        return Codec.getLongLE(buffer, offset + MAX_FLOOR_OFFSET);
    }

    /**
     * CashOrderQty
     *
     * @return the raw integer, the value times ten to the power of CASH_ORDER_QTY_DECIMALS
     */
    public long cashOrderQty() {
        return Codec.getLongLE(buffer, offset + CASH_ORDER_QTY_OFFSET);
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
    public byte sideRaw() {
        return buffer.getByte(offset + SIDE_OFFSET);
    }

    /**
     * OrdType
     *
     * @return the value, or null when the protocol declares none for {@link #ordTypeRaw()}
     */
    public OrdType ordType() {
        return OrdType.get(ordTypeRaw());
    }

    /**
     * OrdType
     *
     * @return the value as it was sent
     */
    public char ordTypeRaw() {
        return (char) (buffer.getByte(offset + ORD_TYPE_OFFSET) & 0xFF);
    }

    /**
     * MaxPriceLevels
     *
     * @return the value, or null when the protocol declares none for {@link #maxPriceLevelsRaw()}
     */
    public MaxPriceLevels maxPriceLevels() {
        return MaxPriceLevels.get(maxPriceLevelsRaw());
    }

    /**
     * MaxPriceLevels
     *
     * @return the value as it was sent
     */
    public byte maxPriceLevelsRaw() {
        return buffer.getByte(offset + MAX_PRICE_LEVELS_OFFSET);
    }

    /**
     * TimeInForce
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceOptionalRaw()}
     */
    public TimeInForceOptional timeInForceOptional() {
        return TimeInForceOptional.get(timeInForceOptionalRaw());
    }

    /**
     * TimeInForce
     *
     * @return the value as it was sent
     */
    public byte timeInForceOptionalRaw() {
        return buffer.getByte(offset + TIME_IN_FORCE_OPTIONAL_OFFSET);
    }

    /**
     * OrderRestriction
     *
     * @return the value, or null when the protocol declares none for {@link #orderRestrictionOptionalRaw()}
     */
    public OrderRestrictionOptional orderRestrictionOptional() {
        return OrderRestrictionOptional.get(orderRestrictionOptionalRaw());
    }

    /**
     * OrderRestriction
     *
     * @return the value as it was sent
     */
    public byte orderRestrictionOptionalRaw() {
        return buffer.getByte(offset + ORDER_RESTRICTION_OPTIONAL_OFFSET);
    }

    /**
     * TradeThruTime
     *
     * @return the value, or null when the protocol declares none for {@link #tradeThruTimeRaw()}
     */
    public TradeThruTime tradeThruTime() {
        return TradeThruTime.get(tradeThruTimeRaw());
    }

    /**
     * TradeThruTime
     *
     * @return the value as it was sent
     */
    public char tradeThruTimeRaw() {
        return (char) (buffer.getByte(offset + TRADE_THRU_TIME_OFFSET) & 0xFF);
    }

    /**
     * LiquidityType
     *
     * @return the value, or null when the protocol declares none for {@link #liquidityTypeRaw()}
     */
    public LiquidityType liquidityType() {
        return LiquidityType.get(liquidityTypeRaw());
    }

    /**
     * LiquidityType
     *
     * @return the value as it was sent
     */
    public char liquidityTypeRaw() {
        return (char) (buffer.getByte(offset + LIQUIDITY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Account
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView account() {
        return accountView.wrap(buffer, offset + ACCOUNT_OFFSET);
    }

    /**
     * SecondaryClOrdID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView secondaryClOrdId() {
        return secondaryClOrdIdView.wrap(buffer, offset + SECONDARY_CL_ORD_ID_OFFSET);
    }

    /**
     * ClientCode
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientCode() {
        return clientCodeView.wrap(buffer, offset + CLIENT_CODE_OFFSET);
    }

    /**
     * Board
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView board() {
        return boardView.wrap(buffer, offset + BOARD_OFFSET);
    }

    /**
     * Board
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long boardRaw() {
        return (Codec.getIntBE(buffer, offset + BOARD_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * BrokerRef
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView brokerRef() {
        return brokerRefView.wrap(buffer, offset + BROKER_REF_OFFSET);
    }

    /**
     * ComplianceID
     *
     * @return the value, or null when the protocol declares none for {@link #complianceIdRaw()}
     */
    public ComplianceId complianceId() {
        return ComplianceId.get(complianceIdRaw());
    }

    /**
     * ComplianceID
     *
     * @return the value as it was sent
     */
    public char complianceIdRaw() {
        return (char) (buffer.getByte(offset + COMPLIANCE_ID_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sendingTime=").append(sendingTime());
        builder.append(", clOrdId=").append(Long.toUnsignedString(clOrdId()));
        builder.append(", effectiveTime=").append(Long.toUnsignedString(effectiveTime()));
        builder.append(", price=").append(price());
        builder.append(", orderQty=").append(Long.toUnsignedString(orderQty()));
        builder.append(", maxFloor=").append(Long.toUnsignedString(maxFloor()));
        builder.append(", cashOrderQty=").append(cashOrderQty());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        OrdType ordType = ordType();
        if (ordType == null) {
            builder.append(", ordType=").append(ordTypeRaw());
        }
        else {
            builder.append(", ordType=").append(ordType.name());
        }
        MaxPriceLevels maxPriceLevels = maxPriceLevels();
        if (maxPriceLevels == null) {
            builder.append(", maxPriceLevels=").append(maxPriceLevelsRaw());
        }
        else {
            builder.append(", maxPriceLevels=").append(maxPriceLevels.name());
        }
        TimeInForceOptional timeInForceOptional = timeInForceOptional();
        if (timeInForceOptional == null) {
            builder.append(", timeInForceOptional=").append(timeInForceOptionalRaw());
        }
        else {
            builder.append(", timeInForceOptional=").append(timeInForceOptional.name());
        }
        OrderRestrictionOptional orderRestrictionOptional = orderRestrictionOptional();
        if (orderRestrictionOptional == null) {
            builder.append(", orderRestrictionOptional=").append(orderRestrictionOptionalRaw());
        }
        else {
            builder.append(", orderRestrictionOptional=").append(orderRestrictionOptional.name());
        }
        TradeThruTime tradeThruTime = tradeThruTime();
        if (tradeThruTime == null) {
            builder.append(", tradeThruTime=").append(tradeThruTimeRaw());
        }
        else {
            builder.append(", tradeThruTime=").append(tradeThruTime.name());
        }
        LiquidityType liquidityType = liquidityType();
        if (liquidityType == null) {
            builder.append(", liquidityType=").append(liquidityTypeRaw());
        }
        else {
            builder.append(", liquidityType=").append(liquidityType.name());
        }
        builder.append(", account=").append(account());
        builder.append(", secondaryClOrdId=").append(secondaryClOrdId());
        builder.append(", clientCode=").append(clientCode());
        builder.append(", board=").append(board());
        builder.append(", symbol=").append(symbol());
        builder.append(", brokerRef=").append(brokerRef());
        ComplianceId complianceId = complianceId();
        if (complianceId == null) {
            builder.append(", complianceId=").append(complianceIdRaw());
        }
        else {
            builder.append(", complianceId=").append(complianceId.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
