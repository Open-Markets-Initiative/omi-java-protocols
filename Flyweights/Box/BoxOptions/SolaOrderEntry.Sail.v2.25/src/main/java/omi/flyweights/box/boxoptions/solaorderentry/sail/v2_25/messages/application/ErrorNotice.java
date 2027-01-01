package omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.messages.application;

import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Codec;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Flyweight;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Message;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.TextView;

/**
 * Represents the ErrorNotice message from the SolaOrderEntry protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ErrorNotice extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Error Notice";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 358;

    /**
     * Where {@link #errorCode()} starts, from the message's start.
     */
    public static final int ERROR_CODE_OFFSET = 0;

    /**
     * Where {@link #errorDescription()} starts, from the message's start.
     */
    public static final int ERROR_DESCRIPTION_OFFSET = 4;

    /**
     * Where {@link #group()} starts, from the message's start.
     */
    public static final int GROUP_OFFSET = 104;

    /**
     * Where {@link #instrumentOptional()} starts, from the message's start.
     */
    public static final int INSTRUMENT_OPTIONAL_OFFSET = 106;

    /**
     * Where {@link #orderIdErrorNotice()} starts, from the message's start.
     */
    public static final int ORDER_ID_ERROR_NOTICE_OFFSET = 110;

    /**
     * Where {@link #auctionIdOptional()} starts, from the message's start.
     */
    public static final int AUCTION_ID_OPTIONAL_OFFSET = 130;

    /**
     * Where {@link #originalMessageType()} starts, from the message's start.
     */
    public static final int ORIGINAL_MESSAGE_TYPE_OFFSET = 136;

    /**
     * Where {@link #errorDetail()} starts, from the message's start.
     */
    public static final int ERROR_DETAIL_OFFSET = 138;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 338;

    private final TextView errorDescriptionView = new TextView(100, (byte) ' ', false, true);

    private final TextView groupView = new TextView(2, (byte) '0', true, false);

    private final TextView instrumentOptionalView = new TextView(4, (byte) '0', true, false);

    private final TextView orderIdErrorNoticeView = new TextView(20, (byte) ' ', false, true);

    private final TextView originalMessageTypeView = new TextView(2, (byte) '0', true, false);

    private final TextView errorDetailView = new TextView(200, (byte) ' ', false, true);

    private final TextView clientOrderIdView = new TextView(20, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ErrorNotice() {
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
     * Refer to Error Codes for error code definitions.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long errorCode() {
        return Codec.getDigits(buffer, offset + ERROR_CODE_OFFSET, 4);
    }

    /**
     * Stated inline as String (100)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView errorDescription() {
        return errorDescriptionView.wrap(buffer, offset + ERROR_DESCRIPTION_OFFSET);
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
     * Client Order Id Unique identifier for orders as assigned by participants. Trailing blanks are not significant.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderIdErrorNotice() {
        return orderIdErrorNoticeView.wrap(buffer, offset + ORDER_ID_ERROR_NOTICE_OFFSET);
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
     * Type of Message
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView originalMessageType() {
        return originalMessageTypeView.wrap(buffer, offset + ORIGINAL_MESSAGE_TYPE_OFFSET);
    }

    /**
     * Type of Message
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long originalMessageTypeRaw() {
        return (Codec.getShortBE(buffer, offset + ORIGINAL_MESSAGE_TYPE_OFFSET) & 0xFFFFL);
    }

    /**
     * Free format text string used to provide additional detail on errors. Left justified, right blank filled Format rules: None of the following ascii characters: ‘%’ (percent sign), ‘,’ (comma), ‘;’ (semi-colon), ‘#’ (pound sign), ‘ “ ’ (double-quote) and ‘|’ (pipe) ASCII characters in the decimal code ranges between 0 and 31 and 127 and up.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView errorDetail() {
        return errorDetailView.wrap(buffer, offset + ERROR_DETAIL_OFFSET);
    }

    /**
     * Client Order Id Unique identifier for orders as assigned by participants. Trailing blanks are not significant.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientOrderId() {
        return clientOrderIdView.wrap(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("errorCode=");
        Codec.appendText(builder, buffer, offset + ERROR_CODE_OFFSET, 4);
        builder.append(", errorDescription=").append(errorDescription());
        builder.append(", group=").append(group());
        builder.append(", instrumentOptional=").append(instrumentOptional());
        builder.append(", orderIdErrorNotice=").append(orderIdErrorNotice());
        builder.append(", auctionIdOptional=");
        Codec.appendText(builder, buffer, offset + AUCTION_ID_OPTIONAL_OFFSET, 6);
        builder.append(", originalMessageType=").append(originalMessageType());
        builder.append(", errorDetail=").append(errorDetail());
        builder.append(", clientOrderId=").append(clientOrderId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
