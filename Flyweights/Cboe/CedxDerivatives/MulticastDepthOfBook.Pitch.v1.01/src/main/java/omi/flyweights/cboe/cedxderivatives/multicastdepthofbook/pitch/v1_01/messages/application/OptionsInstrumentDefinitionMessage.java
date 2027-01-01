package omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_01.messages.application;

import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_01.enums.CallPut;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_01.enums.ListingState;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_01.types.Codec;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_01.types.Flyweight;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_01.types.Message;
import omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_01.types.TextView;

/**
 * Represents the OptionsInstrumentDefinitionMessage message from the MulticastDepthOfBook protocol.
 *
 * <p>
 * Options Instrument Definition Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OptionsInstrumentDefinitionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Options Instrument Definition Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 42;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 4;

    /**
     * Where {@link #productCode()} starts, from the message's start.
     */
    public static final int PRODUCT_CODE_OFFSET = 10;

    /**
     * Where {@link #callPut()} starts, from the message's start.
     */
    public static final int CALL_PUT_OFFSET = 18;

    /**
     * Where {@link #expirationDate()} starts, from the message's start.
     */
    public static final int EXPIRATION_DATE_OFFSET = 19;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 23;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #contractSize()} starts, from the message's start.
     */
    public static final int CONTRACT_SIZE_OFFSET = 31;

    /**
     * Where {@link #listingState()} starts, from the message's start.
     */
    public static final int LISTING_STATE_OFFSET = 33;

    /**
     * Where {@link #priceIncrement()} starts, from the message's start.
     */
    public static final int PRICE_INCREMENT_OFFSET = 34;

    /**
     * The decimal places of {@link #priceIncrement()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_INCREMENT_DECIMALS = 4;

    private final TextView symbolView = new TextView(6, (byte) ' ', false, true);

    private final TextView productCodeView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OptionsInstrumentDefinitionMessage() {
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
     * Nanosecond offset from last unit timestamp
     *
     * @return the value
     */
    public long timeOffset() {
        return Codec.getIntLE(buffer, offset + TIME_OFFSET_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Symbol right padded with spaces
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Symbol right padded with spaces
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Cboe Symbol for underlying Product
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView productCode() {
        return productCodeView.wrap(buffer, offset + PRODUCT_CODE_OFFSET);
    }

    /**
     * Cboe Symbol for underlying Product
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
     * P = Put C = Call
     *
     * @return the value, or null when the protocol declares none for {@link #callPutRaw()}
     */
    public CallPut callPut() {
        return CallPut.get(callPutRaw());
    }

    /**
     * P = Put C = Call
     *
     * @return the value as it was sent
     */
    public char callPutRaw() {
        return (char) (buffer.getByte(offset + CALL_PUT_OFFSET) & 0xFF);
    }

    /**
     * Expiration Date of Instrument
     *
     * @return the value
     */
    public long expirationDate() {
        return Codec.getIntLE(buffer, offset + EXPIRATION_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Strike Price of Instrument
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     */
    public long strikePrice() {
        return Codec.getLongLE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * Contract size of Instrument
     *
     * @return the value
     */
    public int contractSize() {
        return Codec.getShortLE(buffer, offset + CONTRACT_SIZE_OFFSET) & 0xFFFF;
    }

    /**
     * A = Active I = Inactive T = Test
     *
     * @return the value, or null when the protocol declares none for {@link #listingStateRaw()}
     */
    public ListingState listingState() {
        return ListingState.get(listingStateRaw());
    }

    /**
     * A = Active I = Inactive T = Test
     *
     * @return the value as it was sent
     */
    public char listingStateRaw() {
        return (char) (buffer.getByte(offset + LISTING_STATE_OFFSET) & 0xFF);
    }

    /**
     * Minimum Price Increment
     *
     * @return the raw integer, the value times ten to the power of PRICE_INCREMENT_DECIMALS
     */
    public long priceIncrement() {
        return Codec.getLongLE(buffer, offset + PRICE_INCREMENT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", symbol=").append(symbol());
        builder.append(", productCode=").append(productCode());
        CallPut callPut = callPut();
        if (callPut == null) {
            builder.append(", callPut=").append(callPutRaw());
        }
        else {
            builder.append(", callPut=").append(callPut.name());
        }
        builder.append(", expirationDate=").append(expirationDate());
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", contractSize=").append(contractSize());
        ListingState listingState = listingState();
        if (listingState == null) {
            builder.append(", listingState=").append(listingStateRaw());
        }
        else {
            builder.append(", listingState=").append(listingState.name());
        }
        builder.append(", priceIncrement=").append(priceIncrement());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
