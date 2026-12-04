package omi.nasdaq.utp.input.utp.v4_0_b.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.AskLongField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.AskSizeLongField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.BboAskMpidField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.BboAskPriceField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.BboAskSizeField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.BboBidMpidField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.BboBidPriceField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.BboBidSizeField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.BboCondField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.BidLongField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.BidSizeLongField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.CondField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.FeedSequenceField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.MpidField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.OlAskLevelCountField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.OlBidLevelCountField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.OrigField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.PartTokenField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.RiiField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.SymbolLongField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.Timestamp1Field;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.Timestamp2Field;
import omi.nasdaq.utp.input.utp.v4_0_b.groups.OddLotAskAdfFormAttachmentEntry;
import omi.nasdaq.utp.input.utp.v4_0_b.groups.OddLotAskAdfFormAttachmentList;
import omi.nasdaq.utp.input.utp.v4_0_b.groups.OddLotBidAdfFormAttachmentEntry;
import omi.nasdaq.utp.input.utp.v4_0_b.groups.OddLotBidAdfFormAttachmentList;
import omi.nasdaq.utp.input.utp.v4_0_b.types.Field;
import omi.nasdaq.utp.input.utp.v4_0_b.types.Message;
import omi.nasdaq.utp.input.utp.v4_0_b.types.PrintOptions;

/**
 * Represents the FinraAdfCombinedQuoteMessageWithBbo message from the Input protocol.
 *
 * <p>FINRA ADF Combined Quote Message with BBO (QR).</p>
 */
public final class FinraAdfCombinedQuoteMessageWithBbo implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'R';

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 112;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Finra Adf Combined Quote Message With Bbo";

    /**
     * Originating Participant
     */
    private final OrigField orig = new OrigField();

    /**
     * Participant-provided timestamp, nanoseconds since Epoch
     */
    private final Timestamp1Field timestamp1 = new Timestamp1Field();

    /**
     * Message Sequence Number, consecutive positive integers starting at 1
     */
    private final FeedSequenceField feedSequence = new FeedSequenceField();

    /**
     * Participant Token, pass-through value
     */
    private final PartTokenField partToken = new PartTokenField();

    /**
     * FINRA-provided timestamp
     */
    private final Timestamp2Field timestamp2 = new Timestamp2Field();

    /**
     * Security Identifier (long form)
     */
    private final SymbolLongField symbolLong = new SymbolLongField();

    /**
     * Bid Price (long form, implied 6 decimal precision)
     */
    private final BidLongField bidLong = new BidLongField();

    /**
     * Bid Size (long form)
     */
    private final BidSizeLongField bidSizeLong = new BidSizeLongField();

    /**
     * Ask Price (long form, implied 6 decimal precision)
     */
    private final AskLongField askLong = new AskLongField();

    /**
     * Ask Size (long form)
     */
    private final AskSizeLongField askSizeLong = new AskSizeLongField();

    /**
     * Quote Condition code
     */
    private final CondField cond = new CondField();

    /**
     * FINRA Market Participant identifier
     */
    private final MpidField mpid = new MpidField();

    /**
     * Retail Interest Indicator code
     */
    private final RiiField rii = new RiiField();

    /**
     * ADF Best Protected Bid Price
     */
    private final BboBidPriceField bboBidPrice = new BboBidPriceField();

    /**
     * Best Bid Size
     */
    private final BboBidSizeField bboBidSize = new BboBidSizeField();

    /**
     * Best Bid Market Participant
     */
    private final BboBidMpidField bboBidMpid = new BboBidMpidField();

    /**
     * ADF Best Protected Ask Price
     */
    private final BboAskPriceField bboAskPrice = new BboAskPriceField();

    /**
     * Best Ask Size
     */
    private final BboAskSizeField bboAskSize = new BboAskSizeField();

    /**
     * Best Ask Market Participant
     */
    private final BboAskMpidField bboAskMpid = new BboAskMpidField();

    /**
     * BBO Quote Condition
     */
    private final BboCondField bboCond = new BboCondField();

    /**
     * Number of Odd Lot Bid Levels Attached
     */
    private final OlBidLevelCountField olBidLevelCount = new OlBidLevelCountField();

    /**
     * Number of Odd Lot Ask Levels Attached
     */
    private final OlAskLevelCountField olAskLevelCount = new OlAskLevelCountField();

    /**
     * ADF-form Odd Lot Quote Attachment for the bid side, including FINRA mpid attribution. Repeats olBidLevelCount times.
     */
    private final OddLotBidAdfFormAttachmentList oddLotBidAdfFormAttachment = new OddLotBidAdfFormAttachmentList();

    /**
     * ADF-form Odd Lot Quote Attachment for the ask side, including FINRA mpid attribution. Repeats olAskLevelCount times.
     */
    private final OddLotAskAdfFormAttachmentList oddLotAskAdfFormAttachment = new OddLotAskAdfFormAttachmentList();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(orig, timestamp1, feedSequence, partToken, timestamp2, symbolLong, bidLong, bidSizeLong, askLong, askSizeLong, cond, mpid, rii, bboBidPrice, bboBidSize, bboBidMpid, bboAskPrice, bboAskSize, bboAskMpid, bboCond, olBidLevelCount, olAskLevelCount);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Originating Participant
     *
     * @return the Orig field
     */
    public OrigField orig() {
        return orig;
    }

    /**
     * Participant-provided timestamp, nanoseconds since Epoch
     *
     * @return the Timestamp1 field
     */
    public Timestamp1Field timestamp1() {
        return timestamp1;
    }

    /**
     * Message Sequence Number, consecutive positive integers starting at 1
     *
     * @return the FeedSequence field
     */
    public FeedSequenceField feedSequence() {
        return feedSequence;
    }

    /**
     * Participant Token, pass-through value
     *
     * @return the PartToken field
     */
    public PartTokenField partToken() {
        return partToken;
    }

    /**
     * FINRA-provided timestamp
     *
     * @return the Timestamp2 field
     */
    public Timestamp2Field timestamp2() {
        return timestamp2;
    }

    /**
     * Security Identifier (long form)
     *
     * @return the SymbolLong field
     */
    public SymbolLongField symbolLong() {
        return symbolLong;
    }

    /**
     * Bid Price (long form, implied 6 decimal precision)
     *
     * @return the BidLong field
     */
    public BidLongField bidLong() {
        return bidLong;
    }

    /**
     * Bid Size (long form)
     *
     * @return the BidSizeLong field
     */
    public BidSizeLongField bidSizeLong() {
        return bidSizeLong;
    }

    /**
     * Ask Price (long form, implied 6 decimal precision)
     *
     * @return the AskLong field
     */
    public AskLongField askLong() {
        return askLong;
    }

    /**
     * Ask Size (long form)
     *
     * @return the AskSizeLong field
     */
    public AskSizeLongField askSizeLong() {
        return askSizeLong;
    }

    /**
     * Quote Condition code
     *
     * @return the Cond field
     */
    public CondField cond() {
        return cond;
    }

    /**
     * FINRA Market Participant identifier
     *
     * @return the Mpid field
     */
    public MpidField mpid() {
        return mpid;
    }

    /**
     * Retail Interest Indicator code
     *
     * @return the Rii field
     */
    public RiiField rii() {
        return rii;
    }

    /**
     * ADF Best Protected Bid Price
     *
     * @return the BboBidPrice field
     */
    public BboBidPriceField bboBidPrice() {
        return bboBidPrice;
    }

    /**
     * Best Bid Size
     *
     * @return the BboBidSize field
     */
    public BboBidSizeField bboBidSize() {
        return bboBidSize;
    }

    /**
     * Best Bid Market Participant
     *
     * @return the BboBidMpid field
     */
    public BboBidMpidField bboBidMpid() {
        return bboBidMpid;
    }

    /**
     * ADF Best Protected Ask Price
     *
     * @return the BboAskPrice field
     */
    public BboAskPriceField bboAskPrice() {
        return bboAskPrice;
    }

    /**
     * Best Ask Size
     *
     * @return the BboAskSize field
     */
    public BboAskSizeField bboAskSize() {
        return bboAskSize;
    }

    /**
     * Best Ask Market Participant
     *
     * @return the BboAskMpid field
     */
    public BboAskMpidField bboAskMpid() {
        return bboAskMpid;
    }

    /**
     * BBO Quote Condition
     *
     * @return the BboCond field
     */
    public BboCondField bboCond() {
        return bboCond;
    }

    /**
     * Number of Odd Lot Bid Levels Attached
     *
     * @return the OlBidLevelCount field
     */
    public OlBidLevelCountField olBidLevelCount() {
        return olBidLevelCount;
    }

    /**
     * Number of Odd Lot Ask Levels Attached
     *
     * @return the OlAskLevelCount field
     */
    public OlAskLevelCountField olAskLevelCount() {
        return olAskLevelCount;
    }

    /**
     * ADF-form Odd Lot Quote Attachment for the bid side, including FINRA mpid attribution. Repeats olBidLevelCount times.
     *
     * <p>Encode writes this list's size to the OlBidLevelCount field.</p>
     *
     * @return the OddLotBidAdfFormAttachment entries
     */
    public OddLotBidAdfFormAttachmentList oddLotBidAdfFormAttachment() {
        return oddLotBidAdfFormAttachment;
    }

    /**
     * ADF-form Odd Lot Quote Attachment for the ask side, including FINRA mpid attribution. Repeats olAskLevelCount times.
     *
     * <p>Encode writes this list's size to the OlAskLevelCount field.</p>
     *
     * @return the OddLotAskAdfFormAttachment entries
     */
    public OddLotAskAdfFormAttachmentList oddLotAskAdfFormAttachment() {
        return oddLotAskAdfFormAttachment;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + oddLotBidAdfFormAttachment.byteLength() + oddLotAskAdfFormAttachment.byteLength();
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message, for the entries it holds now.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public int[] padding() {
        return new int[0];
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.ofNullable(timestamp1.value());
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        clear();
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < MINIMUM_BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!orig.parse(data, cursor)) {
            return false;
        }
        cursor += OrigField.BYTE_LENGTH;
        if (!timestamp1.parse(data, cursor)) {
            return false;
        }
        cursor += Timestamp1Field.BYTE_LENGTH;
        if (!feedSequence.parse(data, cursor)) {
            return false;
        }
        cursor += FeedSequenceField.BYTE_LENGTH;
        if (!partToken.parse(data, cursor)) {
            return false;
        }
        cursor += PartTokenField.BYTE_LENGTH;
        if (!timestamp2.parse(data, cursor)) {
            return false;
        }
        cursor += Timestamp2Field.BYTE_LENGTH;
        if (!symbolLong.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolLongField.BYTE_LENGTH;
        if (!bidLong.parse(data, cursor)) {
            return false;
        }
        cursor += BidLongField.BYTE_LENGTH;
        if (!bidSizeLong.parse(data, cursor)) {
            return false;
        }
        cursor += BidSizeLongField.BYTE_LENGTH;
        if (!askLong.parse(data, cursor)) {
            return false;
        }
        cursor += AskLongField.BYTE_LENGTH;
        if (!askSizeLong.parse(data, cursor)) {
            return false;
        }
        cursor += AskSizeLongField.BYTE_LENGTH;
        if (!cond.parse(data, cursor)) {
            return false;
        }
        cursor += CondField.BYTE_LENGTH;
        if (!mpid.parse(data, cursor)) {
            return false;
        }
        cursor += MpidField.BYTE_LENGTH;
        if (!rii.parse(data, cursor)) {
            return false;
        }
        cursor += RiiField.BYTE_LENGTH;
        if (!bboBidPrice.parse(data, cursor)) {
            return false;
        }
        cursor += BboBidPriceField.BYTE_LENGTH;
        if (!bboBidSize.parse(data, cursor)) {
            return false;
        }
        cursor += BboBidSizeField.BYTE_LENGTH;
        if (!bboBidMpid.parse(data, cursor)) {
            return false;
        }
        cursor += BboBidMpidField.BYTE_LENGTH;
        if (!bboAskPrice.parse(data, cursor)) {
            return false;
        }
        cursor += BboAskPriceField.BYTE_LENGTH;
        if (!bboAskSize.parse(data, cursor)) {
            return false;
        }
        cursor += BboAskSizeField.BYTE_LENGTH;
        if (!bboAskMpid.parse(data, cursor)) {
            return false;
        }
        cursor += BboAskMpidField.BYTE_LENGTH;
        if (!bboCond.parse(data, cursor)) {
            return false;
        }
        cursor += BboCondField.BYTE_LENGTH;
        if (!olBidLevelCount.parse(data, cursor)) {
            return false;
        }
        cursor += OlBidLevelCountField.BYTE_LENGTH;
        if (!olAskLevelCount.parse(data, cursor)) {
            return false;
        }
        cursor += OlAskLevelCountField.BYTE_LENGTH;
        if (!oddLotBidAdfFormAttachment.parse(data, cursor, end, olBidLevelCount.value())) {
            return false;
        }
        cursor += oddLotBidAdfFormAttachment.byteLength();
        if (end - cursor < 0) {
            return false;
        }
        if (!oddLotAskAdfFormAttachment.parse(data, cursor, end, olAskLevelCount.value())) {
            return false;
        }
        cursor += oddLotAskAdfFormAttachment.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (oddLotBidAdfFormAttachment.size() > 65535) {
            throw new IllegalStateException("oddLotBidAdfFormAttachment holds " + oddLotBidAdfFormAttachment.size() + " entries, more than its count field can state");
        }
        if (oddLotAskAdfFormAttachment.size() > 65535) {
            throw new IllegalStateException("oddLotAskAdfFormAttachment holds " + oddLotAskAdfFormAttachment.size() + " entries, more than its count field can state");
        }
        olBidLevelCount.value(oddLotBidAdfFormAttachment.size());
        olAskLevelCount.value(oddLotAskAdfFormAttachment.size());
        int cursor = offset;
        cursor = orig.encode(data, cursor);
        cursor = timestamp1.encode(data, cursor);
        cursor = feedSequence.encode(data, cursor);
        cursor = partToken.encode(data, cursor);
        cursor = timestamp2.encode(data, cursor);
        cursor = symbolLong.encode(data, cursor);
        cursor = bidLong.encode(data, cursor);
        cursor = bidSizeLong.encode(data, cursor);
        cursor = askLong.encode(data, cursor);
        cursor = askSizeLong.encode(data, cursor);
        cursor = cond.encode(data, cursor);
        cursor = mpid.encode(data, cursor);
        cursor = rii.encode(data, cursor);
        cursor = bboBidPrice.encode(data, cursor);
        cursor = bboBidSize.encode(data, cursor);
        cursor = bboBidMpid.encode(data, cursor);
        cursor = bboAskPrice.encode(data, cursor);
        cursor = bboAskSize.encode(data, cursor);
        cursor = bboAskMpid.encode(data, cursor);
        cursor = bboCond.encode(data, cursor);
        cursor = olBidLevelCount.encode(data, cursor);
        cursor = olAskLevelCount.encode(data, cursor);
        cursor = oddLotBidAdfFormAttachment.encode(data, cursor);
        cursor = oddLotAskAdfFormAttachment.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[byteLength()];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        oddLotBidAdfFormAttachment.clear();
        oddLotAskAdfFormAttachment.clear();
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != olBidLevelCount && field != olAskLevelCount && !field.isRecognized()) {
                return false;
            }
        }
        if (!oddLotBidAdfFormAttachment.isRecognized()) {
            return false;
        }
        return oddLotAskAdfFormAttachment.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != olBidLevelCount && field != olAskLevelCount && !field.isValid()) {
                return false;
            }
        }
        if (!oddLotBidAdfFormAttachment.isValid()) {
            return false;
        }
        if (!oddLotAskAdfFormAttachment.isValid()) {
            return false;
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
        if (!orig.isDecoded()) {
            return Optional.of(orig);
        }
        if (!timestamp1.isDecoded()) {
            return Optional.of(timestamp1);
        }
        if (!feedSequence.isDecoded()) {
            return Optional.of(feedSequence);
        }
        if (!partToken.isDecoded()) {
            return Optional.of(partToken);
        }
        if (!timestamp2.isDecoded()) {
            return Optional.of(timestamp2);
        }
        if (!symbolLong.isDecoded()) {
            return Optional.of(symbolLong);
        }
        if (!bidLong.isDecoded()) {
            return Optional.of(bidLong);
        }
        if (!bidSizeLong.isDecoded()) {
            return Optional.of(bidSizeLong);
        }
        if (!askLong.isDecoded()) {
            return Optional.of(askLong);
        }
        if (!askSizeLong.isDecoded()) {
            return Optional.of(askSizeLong);
        }
        if (!cond.isDecoded()) {
            return Optional.of(cond);
        }
        if (!mpid.isDecoded()) {
            return Optional.of(mpid);
        }
        if (!rii.isDecoded()) {
            return Optional.of(rii);
        }
        if (!bboBidPrice.isDecoded()) {
            return Optional.of(bboBidPrice);
        }
        if (!bboBidSize.isDecoded()) {
            return Optional.of(bboBidSize);
        }
        if (!bboBidMpid.isDecoded()) {
            return Optional.of(bboBidMpid);
        }
        if (!bboAskPrice.isDecoded()) {
            return Optional.of(bboAskPrice);
        }
        if (!bboAskSize.isDecoded()) {
            return Optional.of(bboAskSize);
        }
        if (!bboAskMpid.isDecoded()) {
            return Optional.of(bboAskMpid);
        }
        if (!bboCond.isDecoded()) {
            return Optional.of(bboCond);
        }
        if (!olBidLevelCount.isDecoded()) {
            return Optional.of(olBidLevelCount);
        }
        if (!olAskLevelCount.isDecoded()) {
            return Optional.of(olAskLevelCount);
        }
        if (!oddLotBidAdfFormAttachment.isDecoded()) {
            return Optional.of(oddLotBidAdfFormAttachment.failedEntry().flatMap(OddLotBidAdfFormAttachmentEntry::failedAt).orElse(olBidLevelCount));
        }
        if (!oddLotAskAdfFormAttachment.isDecoded()) {
            return Optional.of(oddLotAskAdfFormAttachment.failedEntry().flatMap(OddLotAskAdfFormAttachmentEntry::failedAt).orElse(olAskLevelCount));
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
            case "Orig" -> Optional.of(orig);
            case "Timestamp1" -> Optional.of(timestamp1);
            case "FeedSequence" -> Optional.of(feedSequence);
            case "PartToken" -> Optional.of(partToken);
            case "Timestamp2" -> Optional.of(timestamp2);
            case "SymbolLong" -> Optional.of(symbolLong);
            case "BidLong" -> Optional.of(bidLong);
            case "BidSizeLong" -> Optional.of(bidSizeLong);
            case "AskLong" -> Optional.of(askLong);
            case "AskSizeLong" -> Optional.of(askSizeLong);
            case "Cond" -> Optional.of(cond);
            case "Mpid" -> Optional.of(mpid);
            case "Rii" -> Optional.of(rii);
            case "BboBidPrice" -> Optional.of(bboBidPrice);
            case "BboBidSize" -> Optional.of(bboBidSize);
            case "BboBidMpid" -> Optional.of(bboBidMpid);
            case "BboAskPrice" -> Optional.of(bboAskPrice);
            case "BboAskSize" -> Optional.of(bboAskSize);
            case "BboAskMpid" -> Optional.of(bboAskMpid);
            case "BboCond" -> Optional.of(bboCond);
            case "OlBidLevelCount" -> Optional.of(olBidLevelCount);
            case "OlAskLevelCount" -> Optional.of(olAskLevelCount);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof FinraAdfCombinedQuoteMessageWithBbo message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(oddLotBidAdfFormAttachment.diffFields(message.oddLotBidAdfFormAttachment));
        changed.addAll(oddLotAskAdfFormAttachment.diffFields(message.oddLotAskAdfFormAttachment));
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
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line. Repeating groups follow the fields.</p>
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
            builder.append(", ");
            oddLotBidAdfFormAttachment.toFormattedString(builder, options);
            builder.append(", ");
            oddLotAskAdfFormAttachment.toFormattedString(builder, options);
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
        oddLotBidAdfFormAttachment.toFormattedString(builder, nested);
        oddLotAskAdfFormAttachment.toFormattedString(builder, nested);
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
        if (!(other instanceof FinraAdfCombinedQuoteMessageWithBbo message)) {
            return false;
        }
        return fields.equals(message.fields) && oddLotBidAdfFormAttachment.equals(message.oddLotBidAdfFormAttachment) && oddLotAskAdfFormAttachment.equals(message.oddLotAskAdfFormAttachment);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, oddLotBidAdfFormAttachment, oddLotAskAdfFormAttachment);
    }
}
