package omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2026_0917.messages.application;

import omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2026_0917.enums.ClientCategory;
import omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2026_0917.groups.QuoteSetEntry;
import omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2026_0917.groups.QuoteSetList;
import omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2026_0917.types.Codec;
import omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2026_0917.types.Flyweight;
import omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2026_0917.types.Message;
import omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2026_0917.types.TextView;

/**
 * Represents the MassQuote message from the GeniumInet protocol.
 *
 * <p>
 * Used by market makers to send two-sided quotes into a market. Allows submission of multiple quotes (currently restricted to 5) in a single message. Quotes for different securities must belong to the same partition. One quote (two-sided) per participant per instrument is allowed. Quotes can be replaced or cancelled by sending a new Mass Quote for the same instrument(s).
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MassQuote extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mass Quote";

    /**
     * The least length of the message in bytes, with no Quote Set entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 49;

    /**
     * Where {@link #orderToken()} starts, from the message's start.
     */
    public static final int ORDER_TOKEN_OFFSET = 0;

    /**
     * Where {@link #clientCategory()} starts, from the message's start.
     */
    public static final int CLIENT_CATEGORY_OFFSET = 14;

    /**
     * Where {@link #clientAccount()} starts, from the message's start.
     */
    public static final int CLIENT_ACCOUNT_OFFSET = 15;

    /**
     * Where {@link #exchangeInfoAlpha()} starts, from the message's start.
     */
    public static final int EXCHANGE_INFO_ALPHA_OFFSET = 31;

    /**
     * Where {@link #noQuoteEntries()} starts, from the message's start.
     */
    public static final int NO_QUOTE_ENTRIES_OFFSET = 47;

    /**
     * Where {@link #quoteSet()} starts, from the message's start.
     */
    public static final int QUOTE_SET_OFFSET = 49;

    private final TextView orderTokenView = new TextView(14, (byte) ' ', false, true);

    private final TextView clientAccountView = new TextView(16, (byte) ' ', false, true);

    private final TextView exchangeInfoAlphaView = new TextView(16, (byte) ' ', false, true);

    private final QuoteSetList quoteSetList = new QuoteSetList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MassQuote() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Quote Set entries as {@link #noQuoteEntries()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = QUOTE_SET_OFFSET + (long) noQuoteEntries() * QuoteSetEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Client-generated order identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderToken() {
        return orderTokenView.wrap(buffer, offset + ORDER_TOKEN_OFFSET);
    }

    /**
     * Type of client. Not used by the derivatives market
     *
     * @return the value, or null when the protocol declares none for {@link #clientCategoryRaw()}
     */
    public ClientCategory clientCategory() {
        return ClientCategory.get(clientCategoryRaw());
    }

    /**
     * Type of client. Not used by the derivatives market
     *
     * @return the value as it was sent
     */
    public short clientCategoryRaw() {
        return (short) (buffer.getByte(offset + CLIENT_CATEGORY_OFFSET) & 0xFF);
    }

    /**
     * Pass-thru field. Mandatory for Fund orders (Agency/Fund Code). Account Info should use this field for the derivatives market
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientAccount() {
        return clientAccountView.wrap(buffer, offset + CLIENT_ACCOUNT_OFFSET);
    }

    /**
     * Client account number
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView exchangeInfoAlpha() {
        return exchangeInfoAlphaView.wrap(buffer, offset + EXCHANGE_INFO_ALPHA_OFFSET);
    }

    /**
     * Number of double-sided quotes in the following QuoteSet repeating group. Currently restricted to a maximum of 5
     *
     * @return the value
     */
    public int noQuoteEntries() {
        return Codec.getShortBE(buffer, offset + NO_QUOTE_ENTRIES_OFFSET) & 0xFFFF;
    }

    /**
     * One double-sided quote entry in a repeating Mass Quote QuoteSet group. Repeats No Quote Entries times, up to a maximum of 5, within the containing Mass Quote message.
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noQuoteEntries()} counts
     */
    public QuoteSetList quoteSet() {
        return quoteSetList.wrap(buffer, offset + QUOTE_SET_OFFSET, noQuoteEntries());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderToken=").append(orderToken());
        ClientCategory clientCategory = clientCategory();
        if (clientCategory == null) {
            builder.append(", clientCategory=").append(clientCategoryRaw());
        }
        else {
            builder.append(", clientCategory=").append(clientCategory.name());
        }
        builder.append(", clientAccount=").append(clientAccount());
        builder.append(", exchangeInfoAlpha=").append(exchangeInfoAlpha());
        builder.append(", noQuoteEntries=").append(noQuoteEntries());
        builder.append(", quoteSet=[");
        QuoteSetList entries = quoteSet();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
