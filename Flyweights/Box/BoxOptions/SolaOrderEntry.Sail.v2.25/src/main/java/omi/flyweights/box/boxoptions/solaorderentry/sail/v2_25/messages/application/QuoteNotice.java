package omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.messages.application;

import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums.Action;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums.OrderType;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums.VerbSide;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Codec;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Flyweight;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Message;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.TextView;

/**
 * Represents the QuoteNotice message from the SolaOrderEntry protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteNotice extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Notice";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 75;

    /**
     * Where {@link #group()} starts, from the message's start.
     */
    public static final int GROUP_OFFSET = 0;

    /**
     * Where {@link #instrumentOptional()} starts, from the message's start.
     */
    public static final int INSTRUMENT_OPTIONAL_OFFSET = 2;

    /**
     * Where {@link #traderId()} starts, from the message's start.
     */
    public static final int TRADER_ID_OFFSET = 6;

    /**
     * Where {@link #referenceIdQuote()} starts, from the message's start.
     */
    public static final int REFERENCE_ID_QUOTE_OFFSET = 14;

    /**
     * Where {@link #verbSide()} starts, from the message's start.
     */
    public static final int VERB_SIDE_OFFSET = 22;

    /**
     * Where {@link #orderType()} starts, from the message's start.
     */
    public static final int ORDER_TYPE_OFFSET = 23;

    /**
     * Where {@link #action()} starts, from the message's start.
     */
    public static final int ACTION_OFFSET = 24;

    /**
     * Where {@link #newQuantity()} starts, from the message's start.
     */
    public static final int NEW_QUANTITY_OFFSET = 25;

    /**
     * Where {@link #newPrice()} starts, from the message's start.
     */
    public static final int NEW_PRICE_OFFSET = 33;

    /**
     * Where {@link #previousQuantity()} starts, from the message's start.
     */
    public static final int PREVIOUS_QUANTITY_OFFSET = 43;

    /**
     * Where {@link #previousPrice()} starts, from the message's start.
     */
    public static final int PREVIOUS_PRICE_OFFSET = 51;

    /**
     * Where {@link #auctionIdOptional()} starts, from the message's start.
     */
    public static final int AUCTION_ID_OPTIONAL_OFFSET = 61;

    /**
     * Where {@link #originalReferenceIdQuoteOrOrderId()} starts, from the message's start.
     */
    public static final int ORIGINAL_REFERENCE_ID_QUOTE_OR_ORDER_ID_OFFSET = 67;

    private final TextView groupView = new TextView(2, (byte) '0', true, false);

    private final TextView instrumentOptionalView = new TextView(4, (byte) '0', true, false);

    private final TextView traderIdView = new TextView(8, (byte) '0', true, false);

    private final TextView referenceIdQuoteView = new TextView(8, (byte) '0', true, false);

    private final TextView newPriceView = new TextView(10, (byte) '0', true, false);

    private final TextView previousPriceView = new TextView(10, (byte) '0', true, false);

    private final TextView originalReferenceIdQuoteOrOrderIdView = new TextView(8, (byte) '0', true, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteNotice() {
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
     * Group Identification within the system. A Group is composed of instruments and is usually associated with a specific underlying.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView group() {
        return groupView.wrap(buffer, offset + GROUP_OFFSET);
    }

    /**
     * Group Identification within the system. A Group is composed of instruments and is usually associated with a specific underlying.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long groupRaw() {
        return (Codec.getShortBE(buffer, offset + GROUP_OFFSET) & 0xFFFFL);
    }

    /**
     * Instrument identification within a Group
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentOptional() {
        return instrumentOptionalView.wrap(buffer, offset + INSTRUMENT_OPTIONAL_OFFSET);
    }

    /**
     * Instrument identification within a Group
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long instrumentOptionalRaw() {
        return (Codec.getIntBE(buffer, offset + INSTRUMENT_OPTIONAL_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Identifies the trader 4 first characters: Firm Identifier 4 Last characters: Trader Identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView traderId() {
        return traderIdView.wrap(buffer, offset + TRADER_ID_OFFSET);
    }

    /**
     * Identifies the trader 4 first characters: Firm Identifier 4 Last characters: Trader Identifier
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long traderIdRaw() {
        return Codec.getLongBE(buffer, offset + TRADER_ID_OFFSET);
    }

    /**
     * If entered by Participant Quote ID is validated against the Quote ID received in the KD “Sail Bulk Quote Acknowledgment message”, On failed validation the system returns an ER “Sail Error Notice” message with the expected Quote ID. An empty Quote ID is accepted and not validated by the system. An empty Quote ID is defined as follows: All ‘ ‘ (blank) spaces 00000000 On all outbound messages with Quote ID, the Quote ID corresponds to the Quote ID referenced in the KD message.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView referenceIdQuote() {
        return referenceIdQuoteView.wrap(buffer, offset + REFERENCE_ID_QUOTE_OFFSET);
    }

    /**
     * If entered by Participant Quote ID is validated against the Quote ID received in the KD “Sail Bulk Quote Acknowledgment message”, On failed validation the system returns an ER “Sail Error Notice” message with the expected Quote ID. An empty Quote ID is accepted and not validated by the system. An empty Quote ID is defined as follows: All ‘ ‘ (blank) spaces 00000000 On all outbound messages with Quote ID, the Quote ID corresponds to the Quote ID referenced in the KD message.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long referenceIdQuoteRaw() {
        return Codec.getLongBE(buffer, offset + REFERENCE_ID_QUOTE_OFFSET);
    }

    /**
     * Identifies an order/quote side B: Buy S: Sell
     *
     * @return the value, or null when the protocol declares none for {@link #verbSideRaw()}
     */
    public VerbSide verbSide() {
        return VerbSide.get(verbSideRaw());
    }

    /**
     * Identifies an order/quote side B: Buy S: Sell
     *
     * @return the value as it was sent
     */
    public char verbSideRaw() {
        return (char) (buffer.getByte(offset + VERB_SIDE_OFFSET) & 0xFF);
    }

    /**
     * O: Order Q: Quote
     *
     * @return the value, or null when the protocol declares none for {@link #orderTypeRaw()}
     */
    public OrderType orderType() {
        return OrderType.get(orderTypeRaw());
    }

    /**
     * O: Order Q: Quote
     *
     * @return the value as it was sent
     */
    public char orderTypeRaw() {
        return (char) (buffer.getByte(offset + ORDER_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Q: Quantity Update S: Shelved U: Un-shelved
     *
     * @return the value, or null when the protocol declares none for {@link #actionRaw()}
     */
    public Action action() {
        return Action.get(actionRaw());
    }

    /**
     * Q: Quantity Update S: Shelved U: Un-shelved
     *
     * @return the value as it was sent
     */
    public char actionRaw() {
        return (char) (buffer.getByte(offset + ACTION_OFFSET) & 0xFF);
    }

    /**
     * Number of contracts or shares
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long newQuantity() {
        return Codec.getDigits(buffer, offset + NEW_QUANTITY_OFFSET, 8);
    }

    /**
     * Price with format indicator and price mantissa Format indicator (1): If the format indicator is Alpha, it means that the price is negative (A means negative value with no decimal, B means negative value with 1 decimal, C means negative value with 2 decimals, etc.). If the format indicator is Numeric, it means that the price is positive (0 means positive value with no decimal, 1 means positive value with one decimal, 2 means positive value with 2 decimals, etc.). If the format indicator is set to spaces, it means that the price is not significant. Price mantissa (9): Represents the price value including the number of decimals defined in the format indicator. Examples: Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 Format indicator = A; Price mantissa = 3567838; Price = -3567838 Format indicator = ; Price mantissa = 3567838; Price = not significant
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView newPrice() {
        return newPriceView.wrap(buffer, offset + NEW_PRICE_OFFSET);
    }

    /**
     * Number of contracts or shares
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long previousQuantity() {
        return Codec.getDigits(buffer, offset + PREVIOUS_QUANTITY_OFFSET, 8);
    }

    /**
     * Price with format indicator and price mantissa Format indicator (1): If the format indicator is Alpha, it means that the price is negative (A means negative value with no decimal, B means negative value with 1 decimal, C means negative value with 2 decimals, etc.). If the format indicator is Numeric, it means that the price is positive (0 means positive value with no decimal, 1 means positive value with one decimal, 2 means positive value with 2 decimals, etc.). If the format indicator is set to spaces, it means that the price is not significant. Price mantissa (9): Represents the price value including the number of decimals defined in the format indicator. Examples: Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 Format indicator = A; Price mantissa = 3567838; Price = -3567838 Format indicator = ; Price mantissa = 3567838; Price = not significant
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView previousPrice() {
        return previousPriceView.wrap(buffer, offset + PREVIOUS_PRICE_OFFSET);
    }

    /**
     * Identifies the number of an auction (Improvement Phase). It is a sequential number which is unique per Instrument and per Trading Day. Current Auction identifier if the trade occurred during an auction.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long auctionIdOptional() {
        return Codec.getDigits(buffer, offset + AUCTION_ID_OPTIONAL_OFFSET, 6);
    }

    /**
     * Identifies an order. Associated with Group ID and Instrument ID; it is the Order Key identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView originalReferenceIdQuoteOrOrderId() {
        return originalReferenceIdQuoteOrOrderIdView.wrap(buffer, offset + ORIGINAL_REFERENCE_ID_QUOTE_OR_ORDER_ID_OFFSET);
    }

    /**
     * Identifies an order. Associated with Group ID and Instrument ID; it is the Order Key identifier
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long originalReferenceIdQuoteOrOrderIdRaw() {
        return Codec.getLongBE(buffer, offset + ORIGINAL_REFERENCE_ID_QUOTE_OR_ORDER_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("group=").append(group());
        builder.append(", instrumentOptional=").append(instrumentOptional());
        builder.append(", traderId=").append(traderId());
        builder.append(", referenceIdQuote=").append(referenceIdQuote());
        VerbSide verbSide = verbSide();
        if (verbSide == null) {
            builder.append(", verbSide=").append(verbSideRaw());
        }
        else {
            builder.append(", verbSide=").append(verbSide.name());
        }
        OrderType orderType = orderType();
        if (orderType == null) {
            builder.append(", orderType=").append(orderTypeRaw());
        }
        else {
            builder.append(", orderType=").append(orderType.name());
        }
        Action action = action();
        if (action == null) {
            builder.append(", action=").append(actionRaw());
        }
        else {
            builder.append(", action=").append(action.name());
        }
        builder.append(", newQuantity=");
        Codec.appendText(builder, buffer, offset + NEW_QUANTITY_OFFSET, 8);
        builder.append(", newPrice=").append(newPrice());
        builder.append(", previousQuantity=");
        Codec.appendText(builder, buffer, offset + PREVIOUS_QUANTITY_OFFSET, 8);
        builder.append(", previousPrice=").append(previousPrice());
        builder.append(", auctionIdOptional=");
        Codec.appendText(builder, buffer, offset + AUCTION_ID_OPTIONAL_OFFSET, 6);
        builder.append(", originalReferenceIdQuoteOrOrderId=").append(originalReferenceIdQuoteOrOrderId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
