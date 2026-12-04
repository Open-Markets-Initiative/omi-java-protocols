package omi.flyweights.jse.itac.marketdata.mitch.v4_07.messages.application;

import omi.flyweights.jse.itac.marketdata.mitch.v4_07.enums.SubBook;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.Codec;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.Flyweight;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.Message;

/**
 * Represents the ExtendedStatisticsMessage message from the MarketData protocol.
 *
 * <p>
 * Disseminates the intraday statistics of an instrument. Values that are not set or have been withdrawn are negative, except Volume and Number of Trades which are zero.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExtendedStatisticsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Extended Statistics Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 137;

    /**
     * Where {@link #nanosecond()} starts, from the message's start.
     */
    public static final int NANOSECOND_OFFSET = 0;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 4;

    /**
     * Where {@link #highPrice()} starts, from the message's start.
     */
    public static final int HIGH_PRICE_OFFSET = 8;

    /**
     * The decimal places of {@link #highPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGH_PRICE_DECIMALS = 8;

    /**
     * Where {@link #lowPrice()} starts, from the message's start.
     */
    public static final int LOW_PRICE_OFFSET = 16;

    /**
     * The decimal places of {@link #lowPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LOW_PRICE_DECIMALS = 8;

    /**
     * Where {@link #vwap()} starts, from the message's start.
     */
    public static final int VWAP_OFFSET = 24;

    /**
     * The decimal places of {@link #vwap()}: its raw integer is the value times ten to this power.
     */
    public static final int VWAP_DECIMALS = 8;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 32;

    /**
     * Where {@link #turnover()} starts, from the message's start.
     */
    public static final int TURNOVER_OFFSET = 36;

    /**
     * The decimal places of {@link #turnover()}: its raw integer is the value times ten to this power.
     */
    public static final int TURNOVER_DECIMALS = 4;

    /**
     * Where {@link #numberOfTrades()} starts, from the message's start.
     */
    public static final int NUMBER_OF_TRADES_OFFSET = 44;

    /**
     * Where {@link #subBook()} starts, from the message's start.
     */
    public static final int SUB_BOOK_OFFSET = 56;

    /**
     * Where {@link #notionalExposure()} starts, from the message's start.
     */
    public static final int NOTIONAL_EXPOSURE_OFFSET = 57;

    /**
     * The decimal places of {@link #notionalExposure()}: its raw integer is the value times ten to this power.
     */
    public static final int NOTIONAL_EXPOSURE_DECIMALS = 4;

    /**
     * Where {@link #notionalDeltaExposure()} starts, from the message's start.
     */
    public static final int NOTIONAL_DELTA_EXPOSURE_OFFSET = 65;

    /**
     * The decimal places of {@link #notionalDeltaExposure()}: its raw integer is the value times ten to this power.
     */
    public static final int NOTIONAL_DELTA_EXPOSURE_DECIMALS = 4;

    /**
     * Where {@link #openInterest()} starts, from the message's start.
     */
    public static final int OPEN_INTEREST_OFFSET = 73;

    /**
     * The decimal places of {@link #openInterest()}: its raw integer is the value times ten to this power.
     */
    public static final int OPEN_INTEREST_DECIMALS = 8;

    /**
     * Where {@link #theoreticalPrice()} starts, from the message's start.
     */
    public static final int THEORETICAL_PRICE_OFFSET = 81;

    /**
     * The decimal places of {@link #theoreticalPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int THEORETICAL_PRICE_DECIMALS = 8;

    /**
     * Where {@link #delta()} starts, from the message's start.
     */
    public static final int DELTA_OFFSET = 89;

    /**
     * The decimal places of {@link #delta()}: its raw integer is the value times ten to this power.
     */
    public static final int DELTA_DECIMALS = 8;

    /**
     * Where {@link #gamma()} starts, from the message's start.
     */
    public static final int GAMMA_OFFSET = 97;

    /**
     * The decimal places of {@link #gamma()}: its raw integer is the value times ten to this power.
     */
    public static final int GAMMA_DECIMALS = 8;

    /**
     * Where {@link #vega()} starts, from the message's start.
     */
    public static final int VEGA_OFFSET = 105;

    /**
     * The decimal places of {@link #vega()}: its raw integer is the value times ten to this power.
     */
    public static final int VEGA_DECIMALS = 8;

    /**
     * Where {@link #theta()} starts, from the message's start.
     */
    public static final int THETA_OFFSET = 113;

    /**
     * The decimal places of {@link #theta()}: its raw integer is the value times ten to this power.
     */
    public static final int THETA_DECIMALS = 8;

    /**
     * Where {@link #rho()} starts, from the message's start.
     */
    public static final int RHO_OFFSET = 121;

    /**
     * The decimal places of {@link #rho()}: its raw integer is the value times ten to this power.
     */
    public static final int RHO_DECIMALS = 8;

    /**
     * Where {@link #volatility()} starts, from the message's start.
     */
    public static final int VOLATILITY_OFFSET = 129;

    /**
     * The decimal places of {@link #volatility()}: its raw integer is the value times ten to this power.
     */
    public static final int VOLATILITY_DECIMALS = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExtendedStatisticsMessage() {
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
     * Nanoseconds since the last Time message.
     *
     * @return the value
     */
    public long nanosecond() {
        return Codec.getIntLE(buffer, offset + NANOSECOND_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Instrument the request relates to. Contains only spaces if it does not relate to an instrument and the Segment field is populated.
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * High price of the instrument.
     *
     * @return the raw integer, the value times ten to the power of HIGH_PRICE_DECIMALS
     */
    public long highPrice() {
        return Codec.getLongLE(buffer, offset + HIGH_PRICE_OFFSET);
    }

    /**
     * Low price of the instrument.
     *
     * @return the raw integer, the value times ten to the power of LOW_PRICE_DECIMALS
     */
    public long lowPrice() {
        return Codec.getLongLE(buffer, offset + LOW_PRICE_OFFSET);
    }

    /**
     * Volume weighted average price of the instrument.
     *
     * @return the raw integer, the value times ten to the power of VWAP_DECIMALS
     */
    public long vwap() {
        return Codec.getLongLE(buffer, offset + VWAP_OFFSET);
    }

    /**
     * Volume of the instrument.
     *
     * @return the value
     */
    public long volume() {
        return Codec.getIntLE(buffer, offset + VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Turnover of the instrument, carrying four implied decimal places rather than eight.
     *
     * @return the raw integer, the value times ten to the power of TURNOVER_DECIMALS
     */
    public long turnover() {
        return Codec.getLongLE(buffer, offset + TURNOVER_OFFSET);
    }

    /**
     * Number of trades for this instrument.
     *
     * @return the value
     */
    public long numberOfTrades() {
        return Codec.getIntLE(buffer, offset + NUMBER_OF_TRADES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Order book to be cleared.
     *
     * @return the value, or null when the protocol declares none for {@link #subBookRaw()}
     */
    public SubBook subBook() {
        return SubBook.get(subBookRaw());
    }

    /**
     * Order book to be cleared.
     *
     * @return the value as it was sent
     */
    public short subBookRaw() {
        return (short) (buffer.getByte(offset + SUB_BOOK_OFFSET) & 0xFF);
    }

    /**
     * Notional exposure, carrying four implied decimal places rather than eight.
     *
     * @return the raw integer, the value times ten to the power of NOTIONAL_EXPOSURE_DECIMALS
     */
    public long notionalExposure() {
        return Codec.getLongLE(buffer, offset + NOTIONAL_EXPOSURE_OFFSET);
    }

    /**
     * Notional exposure updated by the delta of the option based on trade executions, carrying four implied decimal places rather than eight.
     *
     * @return the raw integer, the value times ten to the power of NOTIONAL_DELTA_EXPOSURE_DECIMALS
     */
    public long notionalDeltaExposure() {
        return Codec.getLongLE(buffer, offset + NOTIONAL_DELTA_EXPOSURE_OFFSET);
    }

    /**
     * Open interest of the specified instrument.
     *
     * @return the raw integer, the value times ten to the power of OPEN_INTEREST_DECIMALS
     */
    public long openInterest() {
        return Codec.getLongLE(buffer, offset + OPEN_INTEREST_OFFSET);
    }

    /**
     * Theoretical price of the options trade.
     *
     * @return the raw integer, the value times ten to the power of THEORETICAL_PRICE_DECIMALS
     */
    public long theoreticalPrice() {
        return Codec.getLongLE(buffer, offset + THEORETICAL_PRICE_OFFSET);
    }

    /**
     * Delta value of the options trade.
     *
     * @return the raw integer, the value times ten to the power of DELTA_DECIMALS
     */
    public long delta() {
        return Codec.getLongLE(buffer, offset + DELTA_OFFSET);
    }

    /**
     * Gamma value of the options trade.
     *
     * @return the raw integer, the value times ten to the power of GAMMA_DECIMALS
     */
    public long gamma() {
        return Codec.getLongLE(buffer, offset + GAMMA_OFFSET);
    }

    /**
     * Vega value of the options trade.
     *
     * @return the raw integer, the value times ten to the power of VEGA_DECIMALS
     */
    public long vega() {
        return Codec.getLongLE(buffer, offset + VEGA_OFFSET);
    }

    /**
     * Theta value of the options trade.
     *
     * @return the raw integer, the value times ten to the power of THETA_DECIMALS
     */
    public long theta() {
        return Codec.getLongLE(buffer, offset + THETA_OFFSET);
    }

    /**
     * Rho value of the options trade.
     *
     * @return the raw integer, the value times ten to the power of RHO_DECIMALS
     */
    public long rho() {
        return Codec.getLongLE(buffer, offset + RHO_OFFSET);
    }

    /**
     * Converted volatility of the executed price of the options instrument. Blank for equity instruments.
     *
     * @return the raw integer, the value times ten to the power of VOLATILITY_DECIMALS
     */
    public long volatility() {
        return Codec.getLongLE(buffer, offset + VOLATILITY_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanosecond=").append(nanosecond());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", highPrice=").append(highPrice());
        builder.append(", lowPrice=").append(lowPrice());
        builder.append(", vwap=").append(vwap());
        builder.append(", volume=").append(volume());
        builder.append(", turnover=").append(turnover());
        builder.append(", numberOfTrades=").append(numberOfTrades());
        SubBook subBook = subBook();
        if (subBook == null) {
            builder.append(", subBook=").append(subBookRaw());
        }
        else {
            builder.append(", subBook=").append(subBook.name());
        }
        builder.append(", notionalExposure=").append(notionalExposure());
        builder.append(", notionalDeltaExposure=").append(notionalDeltaExposure());
        builder.append(", openInterest=").append(openInterest());
        builder.append(", theoreticalPrice=").append(theoreticalPrice());
        builder.append(", delta=").append(delta());
        builder.append(", gamma=").append(gamma());
        builder.append(", vega=").append(vega());
        builder.append(", theta=").append(theta());
        builder.append(", rho=").append(rho());
        builder.append(", volatility=").append(volatility());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
