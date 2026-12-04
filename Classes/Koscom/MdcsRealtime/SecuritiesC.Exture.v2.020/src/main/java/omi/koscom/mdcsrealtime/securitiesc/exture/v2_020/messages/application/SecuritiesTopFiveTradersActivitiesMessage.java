package omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.ADesignatedNumberForAnIssueField;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.AskTradingValue1Field;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.AskTradingValue2Field;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.AskTradingValue3Field;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.AskTradingValue4Field;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.AskTradingValue5Field;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.AskTradingVolume1Field;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.AskTradingVolume2Field;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.AskTradingVolume3Field;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.AskTradingVolume4Field;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.AskTradingVolume5Field;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.BidTradingValue1Field;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.BidTradingValue2Field;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.BidTradingValue3Field;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.BidTradingValue4Field;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.BidTradingValue5Field;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.BidTradingVolume1Field;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.BidTradingVolume2Field;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.BidTradingVolume3Field;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.BidTradingVolume4Field;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.BidTradingVolume5Field;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.IsinCodeField;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.MemberNumber1ForAskField;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.MemberNumber1ForBidField;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.MemberNumber2ForAskField;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.MemberNumber2ForBidField;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.MemberNumber3ForAskField;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.MemberNumber3ForBidField;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.MemberNumber4ForAskField;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.MemberNumber4ForBidField;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.MemberNumber5ForAskField;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.fields.MemberNumber5ForBidField;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.types.Field;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.types.Message;
import omi.koscom.mdcsrealtime.securitiesc.exture.v2_020.types.PrintOptions;

/**
 * Represents the SecuritiesTopFiveTradersActivitiesMessage message from the SecuritiesC protocol.
 *
 * <p>Top Five Traders' Activities for KOSPI (Securities A). Top Five Traders' Activities (IFMSSTD0006). Ask/bid member number, traded volume and value for the top five member firms per issue.</p>
 */
public final class SecuritiesTopFiveTradersActivitiesMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 409;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Securities Top Five Traders Activities Message";

    /**
     * ISIN Code.
     */
    private final IsinCodeField isinCode = new IsinCodeField();

    /**
     * A designated number for each issue on a daily basis - Market(Information Product) : KOSPI(Securities A, Securities C), KOSDAQ(Securities B), KONEX(Securities B), Derivatives(DRV A), Spot Gold(Commodit.
     */
    private final ADesignatedNumberForAnIssueField aDesignatedNumberForAnIssue = new ADesignatedNumberForAnIssueField();

    /**
     * Member firm identifier for the #1 ask-side trader.
     */
    private final MemberNumber1ForAskField memberNumber1ForAsk = new MemberNumber1ForAskField();

    /**
     * Ask-side trading volume for the #1 trader.
     */
    private final AskTradingVolume1Field askTradingVolume1 = new AskTradingVolume1Field();

    /**
     * Ask-side trading value for the #1 trader.
     */
    private final AskTradingValue1Field askTradingValue1 = new AskTradingValue1Field();

    /**
     * Member firm identifier for the #1 bid-side trader.
     */
    private final MemberNumber1ForBidField memberNumber1ForBid = new MemberNumber1ForBidField();

    /**
     * Bid-side trading volume for the #1 trader.
     */
    private final BidTradingVolume1Field bidTradingVolume1 = new BidTradingVolume1Field();

    /**
     * Bid-side trading value for the #1 trader.
     */
    private final BidTradingValue1Field bidTradingValue1 = new BidTradingValue1Field();

    /**
     * Member firm identifier for the #2 ask-side trader.
     */
    private final MemberNumber2ForAskField memberNumber2ForAsk = new MemberNumber2ForAskField();

    /**
     * Ask-side trading volume for the #2 trader.
     */
    private final AskTradingVolume2Field askTradingVolume2 = new AskTradingVolume2Field();

    /**
     * Ask-side trading value for the #2 trader.
     */
    private final AskTradingValue2Field askTradingValue2 = new AskTradingValue2Field();

    /**
     * Member firm identifier for the #2 bid-side trader.
     */
    private final MemberNumber2ForBidField memberNumber2ForBid = new MemberNumber2ForBidField();

    /**
     * Bid-side trading volume for the #2 trader.
     */
    private final BidTradingVolume2Field bidTradingVolume2 = new BidTradingVolume2Field();

    /**
     * Bid-side trading value for the #2 trader.
     */
    private final BidTradingValue2Field bidTradingValue2 = new BidTradingValue2Field();

    /**
     * Member firm identifier for the #3 ask-side trader.
     */
    private final MemberNumber3ForAskField memberNumber3ForAsk = new MemberNumber3ForAskField();

    /**
     * Ask-side trading volume for the #3 trader.
     */
    private final AskTradingVolume3Field askTradingVolume3 = new AskTradingVolume3Field();

    /**
     * Ask-side trading value for the #3 trader.
     */
    private final AskTradingValue3Field askTradingValue3 = new AskTradingValue3Field();

    /**
     * Member firm identifier for the #3 bid-side trader.
     */
    private final MemberNumber3ForBidField memberNumber3ForBid = new MemberNumber3ForBidField();

    /**
     * Bid-side trading volume for the #3 trader.
     */
    private final BidTradingVolume3Field bidTradingVolume3 = new BidTradingVolume3Field();

    /**
     * Bid-side trading value for the #3 trader.
     */
    private final BidTradingValue3Field bidTradingValue3 = new BidTradingValue3Field();

    /**
     * Member firm identifier for the #4 ask-side trader.
     */
    private final MemberNumber4ForAskField memberNumber4ForAsk = new MemberNumber4ForAskField();

    /**
     * Ask-side trading volume for the #4 trader.
     */
    private final AskTradingVolume4Field askTradingVolume4 = new AskTradingVolume4Field();

    /**
     * Ask-side trading value for the #4 trader.
     */
    private final AskTradingValue4Field askTradingValue4 = new AskTradingValue4Field();

    /**
     * Member firm identifier for the #4 bid-side trader.
     */
    private final MemberNumber4ForBidField memberNumber4ForBid = new MemberNumber4ForBidField();

    /**
     * Bid-side trading volume for the #4 trader.
     */
    private final BidTradingVolume4Field bidTradingVolume4 = new BidTradingVolume4Field();

    /**
     * Bid-side trading value for the #4 trader.
     */
    private final BidTradingValue4Field bidTradingValue4 = new BidTradingValue4Field();

    /**
     * Member firm identifier for the #5 ask-side trader.
     */
    private final MemberNumber5ForAskField memberNumber5ForAsk = new MemberNumber5ForAskField();

    /**
     * Ask-side trading volume for the #5 trader.
     */
    private final AskTradingVolume5Field askTradingVolume5 = new AskTradingVolume5Field();

    /**
     * Ask-side trading value for the #5 trader.
     */
    private final AskTradingValue5Field askTradingValue5 = new AskTradingValue5Field();

    /**
     * Member firm identifier for the #5 bid-side trader.
     */
    private final MemberNumber5ForBidField memberNumber5ForBid = new MemberNumber5ForBidField();

    /**
     * Bid-side trading volume for the #5 trader.
     */
    private final BidTradingVolume5Field bidTradingVolume5 = new BidTradingVolume5Field();

    /**
     * Bid-side trading value for the #5 trader.
     */
    private final BidTradingValue5Field bidTradingValue5 = new BidTradingValue5Field();

    /**
     * End of text sentinel (0xFF).
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(isinCode, aDesignatedNumberForAnIssue, memberNumber1ForAsk, askTradingVolume1, askTradingValue1, memberNumber1ForBid, bidTradingVolume1, bidTradingValue1, memberNumber2ForAsk, askTradingVolume2, askTradingValue2, memberNumber2ForBid, bidTradingVolume2, bidTradingValue2, memberNumber3ForAsk, askTradingVolume3, askTradingValue3, memberNumber3ForBid, bidTradingVolume3, bidTradingValue3, memberNumber4ForAsk, askTradingVolume4, askTradingValue4, memberNumber4ForBid, bidTradingVolume4, bidTradingValue4, memberNumber5ForAsk, askTradingVolume5, askTradingValue5, memberNumber5ForBid, bidTradingVolume5, bidTradingValue5, endKeyword);

    private byte[] buffer;

    private boolean decoded;

    /**
     * ISIN Code.
     *
     * @return the IsinCode field
     */
    public IsinCodeField isinCode() {
        return isinCode;
    }

    /**
     * A designated number for each issue on a daily basis - Market(Information Product) : KOSPI(Securities A, Securities C), KOSDAQ(Securities B), KONEX(Securities B), Derivatives(DRV A), Spot Gold(Commodit.
     *
     * @return the ADesignatedNumberForAnIssue field
     */
    public ADesignatedNumberForAnIssueField aDesignatedNumberForAnIssue() {
        return aDesignatedNumberForAnIssue;
    }

    /**
     * Member firm identifier for the #1 ask-side trader.
     *
     * @return the MemberNumber1ForAsk field
     */
    public MemberNumber1ForAskField memberNumber1ForAsk() {
        return memberNumber1ForAsk;
    }

    /**
     * Ask-side trading volume for the #1 trader.
     *
     * @return the AskTradingVolume1 field
     */
    public AskTradingVolume1Field askTradingVolume1() {
        return askTradingVolume1;
    }

    /**
     * Ask-side trading value for the #1 trader.
     *
     * @return the AskTradingValue1 field
     */
    public AskTradingValue1Field askTradingValue1() {
        return askTradingValue1;
    }

    /**
     * Member firm identifier for the #1 bid-side trader.
     *
     * @return the MemberNumber1ForBid field
     */
    public MemberNumber1ForBidField memberNumber1ForBid() {
        return memberNumber1ForBid;
    }

    /**
     * Bid-side trading volume for the #1 trader.
     *
     * @return the BidTradingVolume1 field
     */
    public BidTradingVolume1Field bidTradingVolume1() {
        return bidTradingVolume1;
    }

    /**
     * Bid-side trading value for the #1 trader.
     *
     * @return the BidTradingValue1 field
     */
    public BidTradingValue1Field bidTradingValue1() {
        return bidTradingValue1;
    }

    /**
     * Member firm identifier for the #2 ask-side trader.
     *
     * @return the MemberNumber2ForAsk field
     */
    public MemberNumber2ForAskField memberNumber2ForAsk() {
        return memberNumber2ForAsk;
    }

    /**
     * Ask-side trading volume for the #2 trader.
     *
     * @return the AskTradingVolume2 field
     */
    public AskTradingVolume2Field askTradingVolume2() {
        return askTradingVolume2;
    }

    /**
     * Ask-side trading value for the #2 trader.
     *
     * @return the AskTradingValue2 field
     */
    public AskTradingValue2Field askTradingValue2() {
        return askTradingValue2;
    }

    /**
     * Member firm identifier for the #2 bid-side trader.
     *
     * @return the MemberNumber2ForBid field
     */
    public MemberNumber2ForBidField memberNumber2ForBid() {
        return memberNumber2ForBid;
    }

    /**
     * Bid-side trading volume for the #2 trader.
     *
     * @return the BidTradingVolume2 field
     */
    public BidTradingVolume2Field bidTradingVolume2() {
        return bidTradingVolume2;
    }

    /**
     * Bid-side trading value for the #2 trader.
     *
     * @return the BidTradingValue2 field
     */
    public BidTradingValue2Field bidTradingValue2() {
        return bidTradingValue2;
    }

    /**
     * Member firm identifier for the #3 ask-side trader.
     *
     * @return the MemberNumber3ForAsk field
     */
    public MemberNumber3ForAskField memberNumber3ForAsk() {
        return memberNumber3ForAsk;
    }

    /**
     * Ask-side trading volume for the #3 trader.
     *
     * @return the AskTradingVolume3 field
     */
    public AskTradingVolume3Field askTradingVolume3() {
        return askTradingVolume3;
    }

    /**
     * Ask-side trading value for the #3 trader.
     *
     * @return the AskTradingValue3 field
     */
    public AskTradingValue3Field askTradingValue3() {
        return askTradingValue3;
    }

    /**
     * Member firm identifier for the #3 bid-side trader.
     *
     * @return the MemberNumber3ForBid field
     */
    public MemberNumber3ForBidField memberNumber3ForBid() {
        return memberNumber3ForBid;
    }

    /**
     * Bid-side trading volume for the #3 trader.
     *
     * @return the BidTradingVolume3 field
     */
    public BidTradingVolume3Field bidTradingVolume3() {
        return bidTradingVolume3;
    }

    /**
     * Bid-side trading value for the #3 trader.
     *
     * @return the BidTradingValue3 field
     */
    public BidTradingValue3Field bidTradingValue3() {
        return bidTradingValue3;
    }

    /**
     * Member firm identifier for the #4 ask-side trader.
     *
     * @return the MemberNumber4ForAsk field
     */
    public MemberNumber4ForAskField memberNumber4ForAsk() {
        return memberNumber4ForAsk;
    }

    /**
     * Ask-side trading volume for the #4 trader.
     *
     * @return the AskTradingVolume4 field
     */
    public AskTradingVolume4Field askTradingVolume4() {
        return askTradingVolume4;
    }

    /**
     * Ask-side trading value for the #4 trader.
     *
     * @return the AskTradingValue4 field
     */
    public AskTradingValue4Field askTradingValue4() {
        return askTradingValue4;
    }

    /**
     * Member firm identifier for the #4 bid-side trader.
     *
     * @return the MemberNumber4ForBid field
     */
    public MemberNumber4ForBidField memberNumber4ForBid() {
        return memberNumber4ForBid;
    }

    /**
     * Bid-side trading volume for the #4 trader.
     *
     * @return the BidTradingVolume4 field
     */
    public BidTradingVolume4Field bidTradingVolume4() {
        return bidTradingVolume4;
    }

    /**
     * Bid-side trading value for the #4 trader.
     *
     * @return the BidTradingValue4 field
     */
    public BidTradingValue4Field bidTradingValue4() {
        return bidTradingValue4;
    }

    /**
     * Member firm identifier for the #5 ask-side trader.
     *
     * @return the MemberNumber5ForAsk field
     */
    public MemberNumber5ForAskField memberNumber5ForAsk() {
        return memberNumber5ForAsk;
    }

    /**
     * Ask-side trading volume for the #5 trader.
     *
     * @return the AskTradingVolume5 field
     */
    public AskTradingVolume5Field askTradingVolume5() {
        return askTradingVolume5;
    }

    /**
     * Ask-side trading value for the #5 trader.
     *
     * @return the AskTradingValue5 field
     */
    public AskTradingValue5Field askTradingValue5() {
        return askTradingValue5;
    }

    /**
     * Member firm identifier for the #5 bid-side trader.
     *
     * @return the MemberNumber5ForBid field
     */
    public MemberNumber5ForBidField memberNumber5ForBid() {
        return memberNumber5ForBid;
    }

    /**
     * Bid-side trading volume for the #5 trader.
     *
     * @return the BidTradingVolume5 field
     */
    public BidTradingVolume5Field bidTradingVolume5() {
        return bidTradingVolume5;
    }

    /**
     * Bid-side trading value for the #5 trader.
     *
     * @return the BidTradingValue5 field
     */
    public BidTradingValue5Field bidTradingValue5() {
        return bidTradingValue5;
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the EndKeyword field
     */
    public EndKeywordField endKeyword() {
        return endKeyword;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return new int[0];
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.empty();
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        clear();
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!isinCode.parse(data, cursor)) {
            return false;
        }
        cursor += IsinCodeField.BYTE_LENGTH;
        if (!aDesignatedNumberForAnIssue.parse(data, cursor)) {
            return false;
        }
        cursor += ADesignatedNumberForAnIssueField.BYTE_LENGTH;
        if (!memberNumber1ForAsk.parse(data, cursor)) {
            return false;
        }
        cursor += MemberNumber1ForAskField.BYTE_LENGTH;
        if (!askTradingVolume1.parse(data, cursor)) {
            return false;
        }
        cursor += AskTradingVolume1Field.BYTE_LENGTH;
        if (!askTradingValue1.parse(data, cursor)) {
            return false;
        }
        cursor += AskTradingValue1Field.BYTE_LENGTH;
        if (!memberNumber1ForBid.parse(data, cursor)) {
            return false;
        }
        cursor += MemberNumber1ForBidField.BYTE_LENGTH;
        if (!bidTradingVolume1.parse(data, cursor)) {
            return false;
        }
        cursor += BidTradingVolume1Field.BYTE_LENGTH;
        if (!bidTradingValue1.parse(data, cursor)) {
            return false;
        }
        cursor += BidTradingValue1Field.BYTE_LENGTH;
        if (!memberNumber2ForAsk.parse(data, cursor)) {
            return false;
        }
        cursor += MemberNumber2ForAskField.BYTE_LENGTH;
        if (!askTradingVolume2.parse(data, cursor)) {
            return false;
        }
        cursor += AskTradingVolume2Field.BYTE_LENGTH;
        if (!askTradingValue2.parse(data, cursor)) {
            return false;
        }
        cursor += AskTradingValue2Field.BYTE_LENGTH;
        if (!memberNumber2ForBid.parse(data, cursor)) {
            return false;
        }
        cursor += MemberNumber2ForBidField.BYTE_LENGTH;
        if (!bidTradingVolume2.parse(data, cursor)) {
            return false;
        }
        cursor += BidTradingVolume2Field.BYTE_LENGTH;
        if (!bidTradingValue2.parse(data, cursor)) {
            return false;
        }
        cursor += BidTradingValue2Field.BYTE_LENGTH;
        if (!memberNumber3ForAsk.parse(data, cursor)) {
            return false;
        }
        cursor += MemberNumber3ForAskField.BYTE_LENGTH;
        if (!askTradingVolume3.parse(data, cursor)) {
            return false;
        }
        cursor += AskTradingVolume3Field.BYTE_LENGTH;
        if (!askTradingValue3.parse(data, cursor)) {
            return false;
        }
        cursor += AskTradingValue3Field.BYTE_LENGTH;
        if (!memberNumber3ForBid.parse(data, cursor)) {
            return false;
        }
        cursor += MemberNumber3ForBidField.BYTE_LENGTH;
        if (!bidTradingVolume3.parse(data, cursor)) {
            return false;
        }
        cursor += BidTradingVolume3Field.BYTE_LENGTH;
        if (!bidTradingValue3.parse(data, cursor)) {
            return false;
        }
        cursor += BidTradingValue3Field.BYTE_LENGTH;
        if (!memberNumber4ForAsk.parse(data, cursor)) {
            return false;
        }
        cursor += MemberNumber4ForAskField.BYTE_LENGTH;
        if (!askTradingVolume4.parse(data, cursor)) {
            return false;
        }
        cursor += AskTradingVolume4Field.BYTE_LENGTH;
        if (!askTradingValue4.parse(data, cursor)) {
            return false;
        }
        cursor += AskTradingValue4Field.BYTE_LENGTH;
        if (!memberNumber4ForBid.parse(data, cursor)) {
            return false;
        }
        cursor += MemberNumber4ForBidField.BYTE_LENGTH;
        if (!bidTradingVolume4.parse(data, cursor)) {
            return false;
        }
        cursor += BidTradingVolume4Field.BYTE_LENGTH;
        if (!bidTradingValue4.parse(data, cursor)) {
            return false;
        }
        cursor += BidTradingValue4Field.BYTE_LENGTH;
        if (!memberNumber5ForAsk.parse(data, cursor)) {
            return false;
        }
        cursor += MemberNumber5ForAskField.BYTE_LENGTH;
        if (!askTradingVolume5.parse(data, cursor)) {
            return false;
        }
        cursor += AskTradingVolume5Field.BYTE_LENGTH;
        if (!askTradingValue5.parse(data, cursor)) {
            return false;
        }
        cursor += AskTradingValue5Field.BYTE_LENGTH;
        if (!memberNumber5ForBid.parse(data, cursor)) {
            return false;
        }
        cursor += MemberNumber5ForBidField.BYTE_LENGTH;
        if (!bidTradingVolume5.parse(data, cursor)) {
            return false;
        }
        cursor += BidTradingVolume5Field.BYTE_LENGTH;
        if (!bidTradingValue5.parse(data, cursor)) {
            return false;
        }
        cursor += BidTradingValue5Field.BYTE_LENGTH;
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = isinCode.encode(data, cursor);
        cursor = aDesignatedNumberForAnIssue.encode(data, cursor);
        cursor = memberNumber1ForAsk.encode(data, cursor);
        cursor = askTradingVolume1.encode(data, cursor);
        cursor = askTradingValue1.encode(data, cursor);
        cursor = memberNumber1ForBid.encode(data, cursor);
        cursor = bidTradingVolume1.encode(data, cursor);
        cursor = bidTradingValue1.encode(data, cursor);
        cursor = memberNumber2ForAsk.encode(data, cursor);
        cursor = askTradingVolume2.encode(data, cursor);
        cursor = askTradingValue2.encode(data, cursor);
        cursor = memberNumber2ForBid.encode(data, cursor);
        cursor = bidTradingVolume2.encode(data, cursor);
        cursor = bidTradingValue2.encode(data, cursor);
        cursor = memberNumber3ForAsk.encode(data, cursor);
        cursor = askTradingVolume3.encode(data, cursor);
        cursor = askTradingValue3.encode(data, cursor);
        cursor = memberNumber3ForBid.encode(data, cursor);
        cursor = bidTradingVolume3.encode(data, cursor);
        cursor = bidTradingValue3.encode(data, cursor);
        cursor = memberNumber4ForAsk.encode(data, cursor);
        cursor = askTradingVolume4.encode(data, cursor);
        cursor = askTradingValue4.encode(data, cursor);
        cursor = memberNumber4ForBid.encode(data, cursor);
        cursor = bidTradingVolume4.encode(data, cursor);
        cursor = bidTradingValue4.encode(data, cursor);
        cursor = memberNumber5ForAsk.encode(data, cursor);
        cursor = askTradingVolume5.encode(data, cursor);
        cursor = askTradingValue5.encode(data, cursor);
        cursor = memberNumber5ForBid.encode(data, cursor);
        cursor = bidTradingVolume5.encode(data, cursor);
        cursor = bidTradingValue5.encode(data, cursor);
        cursor = endKeyword.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[BYTE_LENGTH];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        for (Field field : fields) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        return isRecognized();
    }

    /**
     * Returns a copy of the bytes this message was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the message bytes, or empty when no decode has been attempted
     */
    @Override
    public Optional<byte[]> raw() {
        if (buffer == null) {
            return Optional.empty();
        }
        return Optional.of(buffer.clone());
    }

    @Override
    public Optional<Field> failedAt() {
        if (buffer == null || decoded) {
            return Optional.empty();
        }
        for (Field field : fields) {
            if (!field.isDecoded()) {
                return Optional.of(field);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return switch (name) {
            case "IsinCode" -> Optional.of(isinCode);
            case "ADesignatedNumberForAnIssue" -> Optional.of(aDesignatedNumberForAnIssue);
            case "MemberNumber1ForAsk" -> Optional.of(memberNumber1ForAsk);
            case "AskTradingVolume1" -> Optional.of(askTradingVolume1);
            case "AskTradingValue1" -> Optional.of(askTradingValue1);
            case "MemberNumber1ForBid" -> Optional.of(memberNumber1ForBid);
            case "BidTradingVolume1" -> Optional.of(bidTradingVolume1);
            case "BidTradingValue1" -> Optional.of(bidTradingValue1);
            case "MemberNumber2ForAsk" -> Optional.of(memberNumber2ForAsk);
            case "AskTradingVolume2" -> Optional.of(askTradingVolume2);
            case "AskTradingValue2" -> Optional.of(askTradingValue2);
            case "MemberNumber2ForBid" -> Optional.of(memberNumber2ForBid);
            case "BidTradingVolume2" -> Optional.of(bidTradingVolume2);
            case "BidTradingValue2" -> Optional.of(bidTradingValue2);
            case "MemberNumber3ForAsk" -> Optional.of(memberNumber3ForAsk);
            case "AskTradingVolume3" -> Optional.of(askTradingVolume3);
            case "AskTradingValue3" -> Optional.of(askTradingValue3);
            case "MemberNumber3ForBid" -> Optional.of(memberNumber3ForBid);
            case "BidTradingVolume3" -> Optional.of(bidTradingVolume3);
            case "BidTradingValue3" -> Optional.of(bidTradingValue3);
            case "MemberNumber4ForAsk" -> Optional.of(memberNumber4ForAsk);
            case "AskTradingVolume4" -> Optional.of(askTradingVolume4);
            case "AskTradingValue4" -> Optional.of(askTradingValue4);
            case "MemberNumber4ForBid" -> Optional.of(memberNumber4ForBid);
            case "BidTradingVolume4" -> Optional.of(bidTradingVolume4);
            case "BidTradingValue4" -> Optional.of(bidTradingValue4);
            case "MemberNumber5ForAsk" -> Optional.of(memberNumber5ForAsk);
            case "AskTradingVolume5" -> Optional.of(askTradingVolume5);
            case "AskTradingValue5" -> Optional.of(askTradingValue5);
            case "MemberNumber5ForBid" -> Optional.of(memberNumber5ForBid);
            case "BidTradingVolume5" -> Optional.of(bidTradingVolume5);
            case "BidTradingValue5" -> Optional.of(bidTradingValue5);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SecuritiesTopFiveTradersActivitiesMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        return changed;
    }

    @Override
    public String toFormattedString(PrintOptions options) {
        StringBuilder builder = new StringBuilder();
        toFormattedString(builder, options);
        return builder.toString();
    }

    /**
     * Appends this message's formatted representation.
     *
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
     *
     * @param builder the destination
     * @param options the display options
     */
    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        if (options.identifier()) {
            builder.append(NAME);
            return;
        }

        if (options.compact()) {
            builder.append(NAME).append(" { ");
            for (int index = 0; index < fields.size(); index++) {
                if (index > 0) {
                    builder.append(", ");
                }
                fields.get(index).toFormattedString(builder, options);
            }
            builder.append(" }");
            return;
        }

        builder.append(options.prefix()).append(NAME).append(System.lineSeparator());
        PrintOptions nested = options.nested();
        for (Field field : fields) {
            builder.append(nested.prefix());
            field.toFormattedString(builder, nested);
            builder.append(System.lineSeparator());
        }
    }

    @Override
    public String toString() {
        return toFormattedString(PrintOptions.DEFAULT);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SecuritiesTopFiveTradersActivitiesMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
