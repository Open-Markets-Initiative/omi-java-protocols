package omi.flyweights.siac.cqs.input.cta.v2_10_b.messages.application;

import omi.flyweights.siac.cqs.input.cta.v2_10_b.enums.InstrumentType;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.types.Codec;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.types.Flyweight;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.types.Message;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.types.TextView;

/**
 * Represents the AuctionStatusMessage message from the Input protocol.
 *
 * <p>
 * Transmitted when a Participant in a CTA eligible security requires Auction Information. Initial Auction Collar is published after the LULD Trading Pause.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AuctionStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Auction Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 99;

    /**
     * Where {@link #securitySymbol()} starts, from the message's start.
     */
    public static final int SECURITY_SYMBOL_OFFSET = 0;

    /**
     * Where {@link #instrumentType()} starts, from the message's start.
     */
    public static final int INSTRUMENT_TYPE_OFFSET = 11;

    /**
     * Where {@link #auctionCollarReferencePrice()} starts, from the message's start.
     */
    public static final int AUCTION_COLLAR_REFERENCE_PRICE_OFFSET = 12;

    /**
     * The decimal places of {@link #auctionCollarReferencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int AUCTION_COLLAR_REFERENCE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #auctionCollarUpperThresholdPrice()} starts, from the message's start.
     */
    public static final int AUCTION_COLLAR_UPPER_THRESHOLD_PRICE_OFFSET = 20;

    /**
     * The decimal places of {@link #auctionCollarUpperThresholdPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int AUCTION_COLLAR_UPPER_THRESHOLD_PRICE_DECIMALS = 6;

    /**
     * Where {@link #auctionCollarLowerThresholdPrice()} starts, from the message's start.
     */
    public static final int AUCTION_COLLAR_LOWER_THRESHOLD_PRICE_OFFSET = 28;

    /**
     * The decimal places of {@link #auctionCollarLowerThresholdPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int AUCTION_COLLAR_LOWER_THRESHOLD_PRICE_DECIMALS = 6;

    /**
     * Where {@link #numberOfExtensions()} starts, from the message's start.
     */
    public static final int NUMBER_OF_EXTENSIONS_OFFSET = 36;

    private final TextView securitySymbolView = new TextView(11, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AuctionStatusMessage() {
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
     * Left justified, space-filled. Root symbol may be 1 to 6 characters with remaining characters available for possible suffixes
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securitySymbol() {
        return securitySymbolView.wrap(buffer, offset + SECURITY_SYMBOL_OFFSET);
    }

    /**
     * Identifies the instrument type relevant to the quote
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentTypeRaw()}
     */
    public InstrumentType instrumentType() {
        return InstrumentType.get(instrumentTypeRaw());
    }

    /**
     * Identifies the instrument type relevant to the quote
     *
     * @return the value as it was sent
     */
    public char instrumentTypeRaw() {
        return (char) (buffer.getByte(offset + INSTRUMENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Price used by the exchange to establish the Auction Collar. Implied 6 decimal places. Optional set to zero
     *
     * @return the raw integer, the value times ten to the power of AUCTION_COLLAR_REFERENCE_PRICE_DECIMALS
     */
    public long auctionCollarReferencePrice() {
        return Codec.getLongBE(buffer, offset + AUCTION_COLLAR_REFERENCE_PRICE_OFFSET);
    }

    /**
     * Latest upper threshold price of the Auction Collar. Implied 6 decimal places. Optional set to zero
     *
     * @return the raw integer, the value times ten to the power of AUCTION_COLLAR_UPPER_THRESHOLD_PRICE_DECIMALS
     */
    public long auctionCollarUpperThresholdPrice() {
        return Codec.getLongBE(buffer, offset + AUCTION_COLLAR_UPPER_THRESHOLD_PRICE_OFFSET);
    }

    /**
     * Latest lower threshold price of the Auction Collar. Implied 6 decimal places. Optional set to zero
     *
     * @return the raw integer, the value times ten to the power of AUCTION_COLLAR_LOWER_THRESHOLD_PRICE_DECIMALS
     */
    public long auctionCollarLowerThresholdPrice() {
        return Codec.getLongBE(buffer, offset + AUCTION_COLLAR_LOWER_THRESHOLD_PRICE_OFFSET);
    }

    /**
     * Number of manual or automatic extensions the applicable auction has received. Optional set to zero
     *
     * @return the value
     */
    public short numberOfExtensions() {
        return (short) (buffer.getByte(offset + NUMBER_OF_EXTENSIONS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securitySymbol=").append(securitySymbol());
        InstrumentType instrumentType = instrumentType();
        if (instrumentType == null) {
            builder.append(", instrumentType=").append(instrumentTypeRaw());
        }
        else {
            builder.append(", instrumentType=").append(instrumentType.name());
        }
        builder.append(", auctionCollarReferencePrice=").append(Long.toUnsignedString(auctionCollarReferencePrice()));
        builder.append(", auctionCollarUpperThresholdPrice=").append(Long.toUnsignedString(auctionCollarUpperThresholdPrice()));
        builder.append(", auctionCollarLowerThresholdPrice=").append(Long.toUnsignedString(auctionCollarLowerThresholdPrice()));
        builder.append(", numberOfExtensions=").append(numberOfExtensions());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
