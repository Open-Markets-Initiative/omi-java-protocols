package omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.messages.application;

import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.types.Message;
import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.types.TextView;

/**
 * Represents the SecuritiesTreasuryStocksTradedMessage message from the ReferenceInfoInvestorActivities protocol.
 *
 * <p>
 * Treasury Stocks Traded Information. Real-time treasury-stock trade dissemination per issue.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecuritiesTreasuryStocksTradedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Securities Treasury Stocks Traded Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 52;

    /**
     * Where {@link #sessionId()} starts, from the message's start.
     */
    public static final int SESSION_ID_OFFSET = 0;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 2;

    /**
     * Where {@link #aDesignatedNumberForAnIssue()} starts, from the message's start.
     */
    public static final int A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET = 14;

    /**
     * Where {@link #tradingPrice()} starts, from the message's start.
     */
    public static final int TRADING_PRICE_OFFSET = 20;

    /**
     * Where {@link #tradingVolume()} starts, from the message's start.
     */
    public static final int TRADING_VOLUME_OFFSET = 31;

    /**
     * Where {@link #bidTreasuryStockDeclarationId()} starts, from the message's start.
     */
    public static final int BID_TREASURY_STOCK_DECLARATION_ID_OFFSET = 41;

    /**
     * Where {@link #askTreasuryStockDeclarationId()} starts, from the message's start.
     */
    public static final int ASK_TREASURY_STOCK_DECLARATION_ID_OFFSET = 46;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 51;

    private final TextView sessionIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView tradingPriceView = new TextView(11, (byte) '0', true, false);

    private final TextView bidTreasuryStockDeclarationIdView = new TextView(5, (byte) ' ', false, true);

    private final TextView askTreasuryStockDeclarationIdView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecuritiesTreasuryStocksTradedMessage() {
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
     * A Session is a subordinate concept of a Board and each session follows different trading methods and rules.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sessionId() {
        return sessionIdView.wrap(buffer, offset + SESSION_ID_OFFSET);
    }

    /**
     * A Session is a subordinate concept of a Board and each session follows different trading methods and rules.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long sessionIdRaw() {
        return (Codec.getShortBE(buffer, offset + SESSION_ID_OFFSET) & 0xFFFFL);
    }

    /**
     * ISIN Code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isinCode() {
        return isinCodeView.wrap(buffer, offset + ISIN_CODE_OFFSET);
    }

    /**
     * A designated number for each issue on a daily basis - Market(Information Product) : KOSPI(Securities A, Securities C), KOSDAQ(Securities B), KONEX(Securities B), Derivatives(DRV A), Spot Gold(Commodit.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long aDesignatedNumberForAnIssue() {
        return Codec.getDigits(buffer, offset + A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET, 6);
    }

    /**
     * The price at which a security is currently selling in the market.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingPrice() {
        return tradingPriceView.wrap(buffer, offset + TRADING_PRICE_OFFSET);
    }

    /**
     * Trading volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long tradingVolume() {
        return Codec.getDigits(buffer, offset + TRADING_VOLUME_OFFSET, 10);
    }

    /**
     * Bid_Treasury Stock Declaration ID 0: N/A N: Treasury Stock_direct_general S: Treasury Stock_direct_stock options 1 - 99999 Treasury Stock_Trust(report sequence number).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bidTreasuryStockDeclarationId() {
        return bidTreasuryStockDeclarationIdView.wrap(buffer, offset + BID_TREASURY_STOCK_DECLARATION_ID_OFFSET);
    }

    /**
     * Bid_Treasury Stock Declaration ID 0: N/A N: Treasury Stock_direct_general S: Treasury Stock_direct_stock options 1 - 99999 Treasury Stock_Trust(report sequence number).
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long bidTreasuryStockDeclarationIdRaw() {
        return Codec.getUnsigned5BE(buffer, offset + BID_TREASURY_STOCK_DECLARATION_ID_OFFSET);
    }

    /**
     * Ask_Treasury Stock Declaration ID 0: N/A N: Treasury Stock_direct_general S: Treasury Stock_direct_stock options 1 - 99999 Treasury Stock_Trust(report sequence number).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView askTreasuryStockDeclarationId() {
        return askTreasuryStockDeclarationIdView.wrap(buffer, offset + ASK_TREASURY_STOCK_DECLARATION_ID_OFFSET);
    }

    /**
     * Ask_Treasury Stock Declaration ID 0: N/A N: Treasury Stock_direct_general S: Treasury Stock_direct_stock options 1 - 99999 Treasury Stock_Trust(report sequence number).
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long askTreasuryStockDeclarationIdRaw() {
        return Codec.getUnsigned5BE(buffer, offset + ASK_TREASURY_STOCK_DECLARATION_ID_OFFSET);
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the value, or null when the protocol declares none for {@link #endKeywordRaw()}
     */
    public EndKeyword endKeyword() {
        return EndKeyword.get(endKeywordRaw());
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the value as it was sent
     */
    public short endKeywordRaw() {
        return (short) (buffer.getByte(offset + END_KEYWORD_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sessionId=").append(sessionId());
        builder.append(", isinCode=").append(isinCode());
        builder.append(", aDesignatedNumberForAnIssue=");
        Codec.appendText(builder, buffer, offset + A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET, 6);
        builder.append(", tradingPrice=").append(tradingPrice());
        builder.append(", tradingVolume=");
        Codec.appendText(builder, buffer, offset + TRADING_VOLUME_OFFSET, 10);
        builder.append(", bidTreasuryStockDeclarationId=").append(bidTreasuryStockDeclarationId());
        builder.append(", askTreasuryStockDeclarationId=").append(askTreasuryStockDeclarationId());
        EndKeyword endKeyword = endKeyword();
        if (endKeyword == null) {
            builder.append(", endKeyword=").append(endKeywordRaw());
        }
        else {
            builder.append(", endKeyword=").append(endKeyword.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
