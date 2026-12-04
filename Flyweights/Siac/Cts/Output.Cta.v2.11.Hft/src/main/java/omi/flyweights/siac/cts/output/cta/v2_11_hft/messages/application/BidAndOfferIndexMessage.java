package omi.flyweights.siac.cts.output.cta.v2_11_hft.messages.application;

import omi.flyweights.siac.cts.output.cta.v2_11_hft.types.Codec;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.types.Flyweight;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.types.Message;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.types.TextView;

/**
 * Represents the BidAndOfferIndexMessage message from the Output protocol.
 *
 * <p>
 * The Bid and Offer Index message contains the index Bid and Offer index values
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BidAndOfferIndexMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Bid And Offer Index Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 27;

    /**
     * Where {@link #indexSymbol()} starts, from the message's start.
     */
    public static final int INDEX_SYMBOL_OFFSET = 0;

    /**
     * Where {@link #bidIndexValue()} starts, from the message's start.
     */
    public static final int BID_INDEX_VALUE_OFFSET = 11;

    /**
     * The decimal places of {@link #bidIndexValue()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_INDEX_VALUE_DECIMALS = 6;

    /**
     * Where {@link #offerIndexValue()} starts, from the message's start.
     */
    public static final int OFFER_INDEX_VALUE_OFFSET = 19;

    /**
     * The decimal places of {@link #offerIndexValue()}: its raw integer is the value times ten to this power.
     */
    public static final int OFFER_INDEX_VALUE_DECIMALS = 6;

    private final TextView indexSymbolView = new TextView(11, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BidAndOfferIndexMessage() {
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
     * Contains the Index symbol. Left justified, space-filled
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indexSymbol() {
        return indexSymbolView.wrap(buffer, offset + INDEX_SYMBOL_OFFSET);
    }

    /**
     * Represents the value of the index's calculation formula using the current Bid values of the component securities. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of BID_INDEX_VALUE_DECIMALS
     */
    public long bidIndexValue() {
        return Codec.getLongBE(buffer, offset + BID_INDEX_VALUE_OFFSET);
    }

    /**
     * Represents the value of the index calculation formula using the current offer values of the component securities. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of OFFER_INDEX_VALUE_DECIMALS
     */
    public long offerIndexValue() {
        return Codec.getLongBE(buffer, offset + OFFER_INDEX_VALUE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("indexSymbol=").append(indexSymbol());
        builder.append(", bidIndexValue=").append(bidIndexValue());
        builder.append(", offerIndexValue=").append(offerIndexValue());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
