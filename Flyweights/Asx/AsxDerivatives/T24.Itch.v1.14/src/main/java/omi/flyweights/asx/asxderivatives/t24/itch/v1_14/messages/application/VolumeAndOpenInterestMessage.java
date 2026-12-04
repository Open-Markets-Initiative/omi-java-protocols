package omi.flyweights.asx.asxderivatives.t24.itch.v1_14.messages.application;

import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.types.Codec;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.types.Flyweight;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_14.types.Message;

/**
 * Represents the VolumeAndOpenInterestMessage message from the T24 protocol.
 *
 * <p>
 * ASX Trade24 disseminates volume and open interest information for each trade date. The VOI Trade Date indicates the trade date to which the information applies.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class VolumeAndOpenInterestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Volume And Open Interest Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 4;

    /**
     * Where {@link #contractNumber()} starts, from the message's start.
     */
    public static final int CONTRACT_NUMBER_OFFSET = 6;

    /**
     * Where {@link #cumulativeVolume()} starts, from the message's start.
     */
    public static final int CUMULATIVE_VOLUME_OFFSET = 10;

    /**
     * Where {@link #openInterest()} starts, from the message's start.
     */
    public static final int OPEN_INTEREST_OFFSET = 14;

    /**
     * Where {@link #voiTradeDate()} starts, from the message's start.
     */
    public static final int VOI_TRADE_DATE_OFFSET = 18;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public VolumeAndOpenInterestMessage() {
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
     * Nanoseconds portion of the timestamp.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trade Date of event as applicable, if Event Code is “P” or “R”, applies to all active trade dates.
     *
     * @return the value
     */
    public int tradeDate() {
        return Codec.getShortBE(buffer, offset + TRADE_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * Contract Number Field Element Identifier
     *
     * @return the value
     */
    public long contractNumber() {
        return Codec.getIntBE(buffer, offset + CONTRACT_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Volume traded or cleared for the specified VOI trade date.
     *
     * @return the value
     */
    public long cumulativeVolume() {
        return Codec.getIntBE(buffer, offset + CUMULATIVE_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of open contracts at end of day for the specified VOI trade date.
     *
     * @return the value
     */
    public long openInterest() {
        return Codec.getIntBE(buffer, offset + OPEN_INTEREST_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trade date to which the VOI information applies.
     *
     * @return the value
     */
    public int voiTradeDate() {
        return Codec.getShortBE(buffer, offset + VOI_TRADE_DATE_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", tradeDate=").append(tradeDate());
        builder.append(", contractNumber=").append(contractNumber());
        builder.append(", cumulativeVolume=").append(cumulativeVolume());
        builder.append(", openInterest=").append(openInterest());
        builder.append(", voiTradeDate=").append(voiTradeDate());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
