package omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application;

import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.enums.NonResident;
import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.enums.OrderSide;
import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.enums.SettlementTerms;
import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.types.Codec;
import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.types.Flyweight;
import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.types.Message;
import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.types.TextView;

/**
 * Represents the OrderBookedTermsMessage message from the QuantumFeedLevel2Recovery protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderBookedTermsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Booked Terms Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 57;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 0;

    /**
     * Where {@link #brokerNumber()} starts, from the message's start.
     */
    public static final int BROKER_NUMBER_OFFSET = 12;

    /**
     * Where {@link #orderSide()} starts, from the message's start.
     */
    public static final int ORDER_SIDE_OFFSET = 14;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 15;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 23;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 6;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 31;

    /**
     * Where {@link #nonResident()} starts, from the message's start.
     */
    public static final int NON_RESIDENT_OFFSET = 35;

    /**
     * Where {@link #settlementTerms()} starts, from the message's start.
     */
    public static final int SETTLEMENT_TERMS_OFFSET = 36;

    /**
     * Where {@link #settlementDate()} starts, from the message's start.
     */
    public static final int SETTLEMENT_DATE_OFFSET = 37;

    /**
     * Where {@link #priorityTimeStamp()} starts, from the message's start.
     */
    public static final int PRIORITY_TIME_STAMP_OFFSET = 41;

    /**
     * Where {@link #tradingSystemTimeStamp()} starts, from the message's start.
     */
    public static final int TRADING_SYSTEM_TIME_STAMP_OFFSET = 49;

    private final TextView symbolView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderBookedTermsMessage() {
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
     * A Unique Alphanumeric Identifier For A Security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * An Exchange Assigned Public Number Uniquely Identifying A Partici Pating Organization
     *
     * @return the value
     */
    public int brokerNumber() {
        return Codec.getShortLE(buffer, offset + BROKER_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Market Side Of An Order
     *
     * @return the value, or null when the protocol declares none for {@link #orderSideRaw()}
     */
    public OrderSide orderSide() {
        return OrderSide.get(orderSideRaw());
    }

    /**
     * Market Side Of An Order
     *
     * @return the value as it was sent
     */
    public char orderSideRaw() {
        return (char) (buffer.getByte(offset + ORDER_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Public Numeric Identifier Assigned To An Order By The Trading System
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * The Price In A Valid Currency
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * The Quantity Of Shares For An Order Or Fill
     *
     * @return the value
     */
    public long volume() {
        return Codec.getIntLE(buffer, offset + VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * A Terms Marker Indicating That Trade Participant Is Not A Canadian Resident
     *
     * @return the value, or null when the protocol declares none for {@link #nonResidentRaw()}
     */
    public NonResident nonResident() {
        return NonResident.get(nonResidentRaw());
    }

    /**
     * A Terms Marker Indicating That Trade Participant Is Not A Canadian Resident
     *
     * @return the value as it was sent
     */
    public char nonResidentRaw() {
        return (char) (buffer.getByte(offset + NON_RESIDENT_OFFSET) & 0xFF);
    }

    /**
     * Settlement Terms Associated With The Order
     *
     * @return the value, or null when the protocol declares none for {@link #settlementTermsRaw()}
     */
    public SettlementTerms settlementTerms() {
        return SettlementTerms.get(settlementTermsRaw());
    }

    /**
     * Settlement Terms Associated With The Order
     *
     * @return the value as it was sent
     */
    public char settlementTermsRaw() {
        return (char) (buffer.getByte(offset + SETTLEMENT_TERMS_OFFSET) & 0xFF);
    }

    /**
     * Settlement Date Associated With The Order
     *
     * @return the value
     */
    public long settlementDate() {
        return Codec.getIntLE(buffer, offset + SETTLEMENT_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Time Stamp Assigned By The Trading Engine To Specify Time Priority Of An Order Orders Are Sequenced In The Order Book Based On Symbol Price And Priority Time Stamp
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long priorityTimeStamp() {
        return Codec.getLongLE(buffer, offset + PRIORITY_TIME_STAMP_OFFSET);
    }

    /**
     * The Time At Which The Event Being Reported Occurred In The Trading Engine
     *
     * @return nanoseconds since the Unix epoch
     */
    public long tradingSystemTimeStamp() {
        return Codec.getLongLE(buffer, offset + TRADING_SYSTEM_TIME_STAMP_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbol=").append(symbol());
        builder.append(", brokerNumber=").append(brokerNumber());
        OrderSide orderSide = orderSide();
        if (orderSide == null) {
            builder.append(", orderSide=").append(orderSideRaw());
        }
        else {
            builder.append(", orderSide=").append(orderSide.name());
        }
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", price=").append(Long.toUnsignedString(price()));
        builder.append(", volume=").append(volume());
        NonResident nonResident = nonResident();
        if (nonResident == null) {
            builder.append(", nonResident=").append(nonResidentRaw());
        }
        else {
            builder.append(", nonResident=").append(nonResident.name());
        }
        SettlementTerms settlementTerms = settlementTerms();
        if (settlementTerms == null) {
            builder.append(", settlementTerms=").append(settlementTermsRaw());
        }
        else {
            builder.append(", settlementTerms=").append(settlementTerms.name());
        }
        builder.append(", settlementDate=").append(settlementDate());
        builder.append(", priorityTimeStamp=").append(Long.toUnsignedString(priorityTimeStamp()));
        builder.append(", tradingSystemTimeStamp=").append(tradingSystemTimeStamp());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
