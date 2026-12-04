package omi.nasdaq.utp.snapshot.utp.v5_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nasdaq.utp.snapshot.utp.v5_0.fields.AskPriceField;
import omi.nasdaq.utp.snapshot.utp.v5_0.fields.AskSizeField;
import omi.nasdaq.utp.snapshot.utp.v5_0.fields.BidPriceField;
import omi.nasdaq.utp.snapshot.utp.v5_0.fields.BidSizeField;
import omi.nasdaq.utp.snapshot.utp.v5_0.fields.BoloAppendageIndicatorField;
import omi.nasdaq.utp.snapshot.utp.v5_0.fields.FinraAdfMpidAppendageIndicatorField;
import omi.nasdaq.utp.snapshot.utp.v5_0.fields.FinraAdfTimestampField;
import omi.nasdaq.utp.snapshot.utp.v5_0.fields.LuldBboIndicatorField;
import omi.nasdaq.utp.snapshot.utp.v5_0.fields.LuldNationalBboIndicatorField;
import omi.nasdaq.utp.snapshot.utp.v5_0.fields.MarketCenterOriginatorField;
import omi.nasdaq.utp.snapshot.utp.v5_0.fields.NbboAppendageIndicatorField;
import omi.nasdaq.utp.snapshot.utp.v5_0.fields.OddLotAttachmentCountField;
import omi.nasdaq.utp.snapshot.utp.v5_0.fields.OddLotAttachmentTypeField;
import omi.nasdaq.utp.snapshot.utp.v5_0.fields.ParticipantTokenField;
import omi.nasdaq.utp.snapshot.utp.v5_0.fields.QuoteConditionField;
import omi.nasdaq.utp.snapshot.utp.v5_0.fields.RetailInterestIndicatorField;
import omi.nasdaq.utp.snapshot.utp.v5_0.fields.SipGeneratedUpdateFlagField;
import omi.nasdaq.utp.snapshot.utp.v5_0.fields.SipTimestampField;
import omi.nasdaq.utp.snapshot.utp.v5_0.fields.SubMarketCenterIdField;
import omi.nasdaq.utp.snapshot.utp.v5_0.fields.SymbolField;
import omi.nasdaq.utp.snapshot.utp.v5_0.fields.TimestampField;
import omi.nasdaq.utp.snapshot.utp.v5_0.groups.UtpAdfMpidOddLotAttachmentEntry;
import omi.nasdaq.utp.snapshot.utp.v5_0.groups.UtpAdfMpidOddLotAttachmentList;
import omi.nasdaq.utp.snapshot.utp.v5_0.structs.BoloAppendageMpidForm;
import omi.nasdaq.utp.snapshot.utp.v5_0.structs.FinraAdfMpidAppendage;
import omi.nasdaq.utp.snapshot.utp.v5_0.structs.NationalBboAppendageLongForm;
import omi.nasdaq.utp.snapshot.utp.v5_0.types.Field;
import omi.nasdaq.utp.snapshot.utp.v5_0.types.Message;
import omi.nasdaq.utp.snapshot.utp.v5_0.types.PrintOptions;

/**
 * Represents the UtpCombinedQuoteMessageLongForm message from the Snapshot protocol.
 *
 * <p>Long-format UTP Combined Quotation Message. The Combined Quote Spin provides the current state of all active participants in the identified security. During the spin, NBBO/BOLO Appendage Indicators are set to 1 until the final participant BBO is disseminated; on the final message they are populated as appropriate.</p>
 */
public final class UtpCombinedQuoteMessageLongForm implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'D';

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 80;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Utp Combined Quote Message Long Form";

    /**
     * Market Center Originator ID
     */
    private final MarketCenterOriginatorField marketCenterOriginator = new MarketCenterOriginatorField();

    /**
     * Sub-Market Center ID
     */
    private final SubMarketCenterIdField subMarketCenterId = new SubMarketCenterIdField();

    /**
     * SIP Timestamp
     */
    private final SipTimestampField sipTimestamp = new SipTimestampField();

    /**
     * Participant Timestamp
     */
    private final TimestampField timestampField = new TimestampField();

    /**
     * Participant Token
     */
    private final ParticipantTokenField participantToken = new ParticipantTokenField();

    /**
     * FINRA ADF Timestamp
     */
    private final FinraAdfTimestampField finraAdfTimestamp = new FinraAdfTimestampField();

    /**
     * Security Identifier
     */
    private final SymbolField symbol = new SymbolField();

    /**
     * Bid Price, 6 implied decimal places
     */
    private final BidPriceField bidPrice = new BidPriceField();

    /**
     * Bid Size
     */
    private final BidSizeField bidSize = new BidSizeField();

    /**
     * Ask Price, 6 implied decimal places
     */
    private final AskPriceField askPrice = new AskPriceField();

    /**
     * Ask Size
     */
    private final AskSizeField askSize = new AskSizeField();

    /**
     * Quote Condition
     */
    private final QuoteConditionField quoteCondition = new QuoteConditionField();

    /**
     * SIP Generated Update Flag
     */
    private final SipGeneratedUpdateFlagField sipGeneratedUpdateFlag = new SipGeneratedUpdateFlagField();

    /**
     * LULD BBO Indicator
     */
    private final LuldBboIndicatorField luldBboIndicator = new LuldBboIndicatorField();

    /**
     * Retail Interest Indicator
     */
    private final RetailInterestIndicatorField retailInterestIndicator = new RetailInterestIndicatorField();

    /**
     * NBBO Appendage Indicator
     */
    private final NbboAppendageIndicatorField nbboAppendageIndicator = new NbboAppendageIndicatorField();

    /**
     * LULD National BBO Indicator
     */
    private final LuldNationalBboIndicatorField luldNationalBboIndicator = new LuldNationalBboIndicatorField();

    /**
     * FINRA ADF MPID Appendage Indicator. Populated with the FINRA ADF update if necessary.
     */
    private final FinraAdfMpidAppendageIndicatorField finraAdfMpidAppendageIndicator = new FinraAdfMpidAppendageIndicatorField();

    /**
     * BOLO Appendage Indicator
     */
    private final BoloAppendageIndicatorField boloAppendageIndicator = new BoloAppendageIndicatorField();

    /**
     * Odd Lot Attachment Type
     */
    private final OddLotAttachmentTypeField oddLotAttachmentType = new OddLotAttachmentTypeField();

    /**
     * Odd Lot Attachment Count
     */
    private final OddLotAttachmentCountField oddLotAttachmentCount = new OddLotAttachmentCountField();

    /**
     * UTP ADF MPID Odd Lot Attachment. Provides one or more odd lot price levels as an attachment to the odd lot or combined quote message, including ADF MPID attribution. Repeats Odd Lot Attachment Count times. ADF Market Participant Identifier is populated with the FINRA ADF MPID update if necessary.
     */
    private final UtpAdfMpidOddLotAttachmentList utpAdfMpidOddLotAttachment = new UtpAdfMpidOddLotAttachmentList();

    /**
     * National BBO Appendage Long-form
     */
    private final NationalBboAppendageLongForm nationalBboAppendageLongForm = new NationalBboAppendageLongForm();

    /**
     * FINRA ADF MPID Appendage
     */
    private final FinraAdfMpidAppendage finraAdfMpidAppendage = new FinraAdfMpidAppendage();

    /**
     * BOLO Appendage MPID Form
     */
    private final BoloAppendageMpidForm boloAppendageMpidForm = new BoloAppendageMpidForm();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(marketCenterOriginator, subMarketCenterId, sipTimestamp, timestampField, participantToken, finraAdfTimestamp, symbol, bidPrice, bidSize, askPrice, askSize, quoteCondition, sipGeneratedUpdateFlag, luldBboIndicator, retailInterestIndicator, nbboAppendageIndicator, luldNationalBboIndicator, finraAdfMpidAppendageIndicator, boloAppendageIndicator, oddLotAttachmentType, oddLotAttachmentCount);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Market Center Originator ID
     *
     * @return the MarketCenterOriginator field
     */
    public MarketCenterOriginatorField marketCenterOriginator() {
        return marketCenterOriginator;
    }

    /**
     * Sub-Market Center ID
     *
     * @return the SubMarketCenterId field
     */
    public SubMarketCenterIdField subMarketCenterId() {
        return subMarketCenterId;
    }

    /**
     * SIP Timestamp
     *
     * @return the SipTimestamp field
     */
    public SipTimestampField sipTimestamp() {
        return sipTimestamp;
    }

    /**
     * Participant Timestamp
     *
     * @return the Timestamp field
     */
    public TimestampField timestampField() {
        return timestampField;
    }

    /**
     * Participant Token
     *
     * @return the ParticipantToken field
     */
    public ParticipantTokenField participantToken() {
        return participantToken;
    }

    /**
     * FINRA ADF Timestamp
     *
     * @return the FinraAdfTimestamp field
     */
    public FinraAdfTimestampField finraAdfTimestamp() {
        return finraAdfTimestamp;
    }

    /**
     * Security Identifier
     *
     * @return the Symbol field
     */
    public SymbolField symbol() {
        return symbol;
    }

    /**
     * Bid Price, 6 implied decimal places
     *
     * @return the BidPrice field
     */
    public BidPriceField bidPrice() {
        return bidPrice;
    }

    /**
     * Bid Size
     *
     * @return the BidSize field
     */
    public BidSizeField bidSize() {
        return bidSize;
    }

    /**
     * Ask Price, 6 implied decimal places
     *
     * @return the AskPrice field
     */
    public AskPriceField askPrice() {
        return askPrice;
    }

    /**
     * Ask Size
     *
     * @return the AskSize field
     */
    public AskSizeField askSize() {
        return askSize;
    }

    /**
     * Quote Condition
     *
     * @return the QuoteCondition field
     */
    public QuoteConditionField quoteCondition() {
        return quoteCondition;
    }

    /**
     * SIP Generated Update Flag
     *
     * @return the SipGeneratedUpdateFlag field
     */
    public SipGeneratedUpdateFlagField sipGeneratedUpdateFlag() {
        return sipGeneratedUpdateFlag;
    }

    /**
     * LULD BBO Indicator
     *
     * @return the LuldBboIndicator field
     */
    public LuldBboIndicatorField luldBboIndicator() {
        return luldBboIndicator;
    }

    /**
     * Retail Interest Indicator
     *
     * @return the RetailInterestIndicator field
     */
    public RetailInterestIndicatorField retailInterestIndicator() {
        return retailInterestIndicator;
    }

    /**
     * NBBO Appendage Indicator
     *
     * @return the NbboAppendageIndicator field
     */
    public NbboAppendageIndicatorField nbboAppendageIndicator() {
        return nbboAppendageIndicator;
    }

    /**
     * LULD National BBO Indicator
     *
     * @return the LuldNationalBboIndicator field
     */
    public LuldNationalBboIndicatorField luldNationalBboIndicator() {
        return luldNationalBboIndicator;
    }

    /**
     * FINRA ADF MPID Appendage Indicator. Populated with the FINRA ADF update if necessary.
     *
     * @return the FinraAdfMpidAppendageIndicator field
     */
    public FinraAdfMpidAppendageIndicatorField finraAdfMpidAppendageIndicator() {
        return finraAdfMpidAppendageIndicator;
    }

    /**
     * BOLO Appendage Indicator
     *
     * @return the BoloAppendageIndicator field
     */
    public BoloAppendageIndicatorField boloAppendageIndicator() {
        return boloAppendageIndicator;
    }

    /**
     * Odd Lot Attachment Type
     *
     * @return the OddLotAttachmentType field
     */
    public OddLotAttachmentTypeField oddLotAttachmentType() {
        return oddLotAttachmentType;
    }

    /**
     * Odd Lot Attachment Count
     *
     * @return the OddLotAttachmentCount field
     */
    public OddLotAttachmentCountField oddLotAttachmentCount() {
        return oddLotAttachmentCount;
    }

    /**
     * UTP ADF MPID Odd Lot Attachment. Provides one or more odd lot price levels as an attachment to the odd lot or combined quote message, including ADF MPID attribution. Repeats Odd Lot Attachment Count times. ADF Market Participant Identifier is populated with the FINRA ADF MPID update if necessary.
     *
     * <p>Encode writes this list's size to the OddLotAttachmentCount field.</p>
     *
     * @return the UtpAdfMpidOddLotAttachment entries
     */
    public UtpAdfMpidOddLotAttachmentList utpAdfMpidOddLotAttachment() {
        return utpAdfMpidOddLotAttachment;
    }

    /**
     * National BBO Appendage Long-form
     *
     * @return the NationalBboAppendageLongForm record
     */
    public NationalBboAppendageLongForm nationalBboAppendageLongForm() {
        return nationalBboAppendageLongForm;
    }

    /**
     * FINRA ADF MPID Appendage
     *
     * @return the FinraAdfMpidAppendage record
     */
    public FinraAdfMpidAppendage finraAdfMpidAppendage() {
        return finraAdfMpidAppendage;
    }

    /**
     * BOLO Appendage MPID Form
     *
     * @return the BoloAppendageMpidForm record
     */
    public BoloAppendageMpidForm boloAppendageMpidForm() {
        return boloAppendageMpidForm;
    }

    /**
     * Returns whether the fields before the NationalBboAppendageLongForm put it on the wire.
     *
     * <p>Decode reads the NationalBboAppendageLongForm where this holds, and encode writes it where this holds, refusing a field holding a value this leaves off the wire, or none this puts on it.</p>
     *
     * @return true when the NationalBboAppendageLongForm is on the wire
     */
    public boolean nationalBboAppendageLongFormPresent() {
        return nbboAppendageIndicator.rawValue() == '3';
    }

    /**
     * Returns whether the fields before the FinraAdfMpidAppendage put it on the wire.
     *
     * <p>Decode reads the FinraAdfMpidAppendage where this holds, and encode writes it where this holds, refusing a field holding a value this leaves off the wire, or none this puts on it.</p>
     *
     * @return true when the FinraAdfMpidAppendage is on the wire
     */
    public boolean finraAdfMpidAppendagePresent() {
        return finraAdfMpidAppendageIndicator.rawValue() == '2';
    }

    /**
     * Returns whether the fields before the BoloAppendageMpidForm put it on the wire.
     *
     * <p>Decode reads the BoloAppendageMpidForm where this holds, and encode writes it where this holds, refusing a field holding a value this leaves off the wire, or none this puts on it.</p>
     *
     * @return true when the BoloAppendageMpidForm is on the wire
     */
    public boolean boloAppendageMpidFormPresent() {
        return boloAppendageIndicator.rawValue() == '5';
    }

    /**
     * Returns whether the fields before the UtpAdfMpidOddLotAttachment put it on the wire.
     *
     * <p>Decode reads the UtpAdfMpidOddLotAttachment where this holds, and encode writes it where this holds, refusing a field holding a value this leaves off the wire, or none this puts on it.</p>
     *
     * @return true when the UtpAdfMpidOddLotAttachment is on the wire
     */
    public boolean utpAdfMpidOddLotAttachmentPresent() {
        return oddLotAttachmentType.rawValue() == '5';
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + (nationalBboAppendageLongFormPresent() ? nationalBboAppendageLongForm.byteLength() : 0) + (finraAdfMpidAppendagePresent() ? finraAdfMpidAppendage.byteLength() : 0) + (boloAppendageMpidFormPresent() ? boloAppendageMpidForm.byteLength() : 0) + (utpAdfMpidOddLotAttachmentPresent() ? utpAdfMpidOddLotAttachment.byteLength() : 0);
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
        return Optional.ofNullable(sipTimestamp.value());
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
        if (!marketCenterOriginator.parse(data, cursor)) {
            return false;
        }
        cursor += MarketCenterOriginatorField.BYTE_LENGTH;
        if (!subMarketCenterId.parse(data, cursor)) {
            return false;
        }
        cursor += SubMarketCenterIdField.BYTE_LENGTH;
        if (!sipTimestamp.parse(data, cursor)) {
            return false;
        }
        cursor += SipTimestampField.BYTE_LENGTH;
        if (!timestampField.parse(data, cursor)) {
            return false;
        }
        cursor += TimestampField.BYTE_LENGTH;
        if (!participantToken.parse(data, cursor)) {
            return false;
        }
        cursor += ParticipantTokenField.BYTE_LENGTH;
        if (!finraAdfTimestamp.parse(data, cursor)) {
            return false;
        }
        cursor += FinraAdfTimestampField.BYTE_LENGTH;
        if (!symbol.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolField.BYTE_LENGTH;
        if (!bidPrice.parse(data, cursor)) {
            return false;
        }
        cursor += BidPriceField.BYTE_LENGTH;
        if (!bidSize.parse(data, cursor)) {
            return false;
        }
        cursor += BidSizeField.BYTE_LENGTH;
        if (!askPrice.parse(data, cursor)) {
            return false;
        }
        cursor += AskPriceField.BYTE_LENGTH;
        if (!askSize.parse(data, cursor)) {
            return false;
        }
        cursor += AskSizeField.BYTE_LENGTH;
        if (!quoteCondition.parse(data, cursor)) {
            return false;
        }
        cursor += QuoteConditionField.BYTE_LENGTH;
        if (!sipGeneratedUpdateFlag.parse(data, cursor)) {
            return false;
        }
        cursor += SipGeneratedUpdateFlagField.BYTE_LENGTH;
        if (!luldBboIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += LuldBboIndicatorField.BYTE_LENGTH;
        if (!retailInterestIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += RetailInterestIndicatorField.BYTE_LENGTH;
        if (!nbboAppendageIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += NbboAppendageIndicatorField.BYTE_LENGTH;
        if (!luldNationalBboIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += LuldNationalBboIndicatorField.BYTE_LENGTH;
        if (!finraAdfMpidAppendageIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += FinraAdfMpidAppendageIndicatorField.BYTE_LENGTH;
        if (!boloAppendageIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += BoloAppendageIndicatorField.BYTE_LENGTH;
        if (!oddLotAttachmentType.parse(data, cursor)) {
            return false;
        }
        cursor += OddLotAttachmentTypeField.BYTE_LENGTH;
        if (!oddLotAttachmentCount.parse(data, cursor)) {
            return false;
        }
        cursor += OddLotAttachmentCountField.BYTE_LENGTH;
        if (nationalBboAppendageLongFormPresent()) {
            if (!nationalBboAppendageLongForm.parseFrom(data, cursor, end)) {
                return false;
            }
            cursor += nationalBboAppendageLongForm.byteLength();
        }
        if (end - cursor < 0) {
            return false;
        }
        if (finraAdfMpidAppendagePresent()) {
            if (!finraAdfMpidAppendage.parseFrom(data, cursor, end)) {
                return false;
            }
            cursor += finraAdfMpidAppendage.byteLength();
        }
        if (end - cursor < 0) {
            return false;
        }
        if (boloAppendageMpidFormPresent()) {
            if (!boloAppendageMpidForm.parseFrom(data, cursor, end)) {
                return false;
            }
            cursor += boloAppendageMpidForm.byteLength();
        }
        if (end - cursor < 0) {
            return false;
        }
        if (!utpAdfMpidOddLotAttachment.parse(data, cursor, end, oddLotAttachmentCount.value())) {
            return false;
        }
        cursor += utpAdfMpidOddLotAttachment.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (utpAdfMpidOddLotAttachment.size() > 65535) {
            throw new IllegalStateException("utpAdfMpidOddLotAttachment holds " + utpAdfMpidOddLotAttachment.size() + " entries, more than its count field can state");
        }
        oddLotAttachmentCount.value(utpAdfMpidOddLotAttachment.size());
        int cursor = offset;
        cursor = marketCenterOriginator.encode(data, cursor);
        cursor = subMarketCenterId.encode(data, cursor);
        cursor = sipTimestamp.encode(data, cursor);
        cursor = timestampField.encode(data, cursor);
        cursor = participantToken.encode(data, cursor);
        cursor = finraAdfTimestamp.encode(data, cursor);
        cursor = symbol.encode(data, cursor);
        cursor = bidPrice.encode(data, cursor);
        cursor = bidSize.encode(data, cursor);
        cursor = askPrice.encode(data, cursor);
        cursor = askSize.encode(data, cursor);
        cursor = quoteCondition.encode(data, cursor);
        cursor = sipGeneratedUpdateFlag.encode(data, cursor);
        cursor = luldBboIndicator.encode(data, cursor);
        cursor = retailInterestIndicator.encode(data, cursor);
        cursor = nbboAppendageIndicator.encode(data, cursor);
        cursor = luldNationalBboIndicator.encode(data, cursor);
        cursor = finraAdfMpidAppendageIndicator.encode(data, cursor);
        cursor = boloAppendageIndicator.encode(data, cursor);
        cursor = oddLotAttachmentType.encode(data, cursor);
        cursor = oddLotAttachmentCount.encode(data, cursor);
        if (nationalBboAppendageLongFormPresent()) {
            cursor = nationalBboAppendageLongForm.encode(data, cursor);
        }
        if (finraAdfMpidAppendagePresent()) {
            cursor = finraAdfMpidAppendage.encode(data, cursor);
        }
        if (boloAppendageMpidFormPresent()) {
            cursor = boloAppendageMpidForm.encode(data, cursor);
        }
        cursor = utpAdfMpidOddLotAttachment.encode(data, cursor);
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
        nationalBboAppendageLongForm.clear();
        finraAdfMpidAppendage.clear();
        boloAppendageMpidForm.clear();
        utpAdfMpidOddLotAttachment.clear();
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
            if (field != oddLotAttachmentCount && !field.isRecognized()) {
                return false;
            }
        }
        if (nationalBboAppendageLongFormPresent() && !nationalBboAppendageLongForm.isRecognized()) {
            return false;
        }
        if (finraAdfMpidAppendagePresent() && !finraAdfMpidAppendage.isRecognized()) {
            return false;
        }
        if (boloAppendageMpidFormPresent() && !boloAppendageMpidForm.isRecognized()) {
            return false;
        }
        return !utpAdfMpidOddLotAttachmentPresent() || utpAdfMpidOddLotAttachment.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != oddLotAttachmentCount && !field.isValid()) {
                return false;
            }
        }
        if (nationalBboAppendageLongFormPresent() && !nationalBboAppendageLongForm.isValid()) {
            return false;
        }
        if (finraAdfMpidAppendagePresent() && !finraAdfMpidAppendage.isValid()) {
            return false;
        }
        if (boloAppendageMpidFormPresent() && !boloAppendageMpidForm.isValid()) {
            return false;
        }
        if (utpAdfMpidOddLotAttachmentPresent() && !utpAdfMpidOddLotAttachment.isValid()) {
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
        if (!marketCenterOriginator.isDecoded()) {
            return Optional.of(marketCenterOriginator);
        }
        if (!subMarketCenterId.isDecoded()) {
            return Optional.of(subMarketCenterId);
        }
        if (!sipTimestamp.isDecoded()) {
            return Optional.of(sipTimestamp);
        }
        if (!timestampField.isDecoded()) {
            return Optional.of(timestampField);
        }
        if (!participantToken.isDecoded()) {
            return Optional.of(participantToken);
        }
        if (!finraAdfTimestamp.isDecoded()) {
            return Optional.of(finraAdfTimestamp);
        }
        if (!symbol.isDecoded()) {
            return Optional.of(symbol);
        }
        if (!bidPrice.isDecoded()) {
            return Optional.of(bidPrice);
        }
        if (!bidSize.isDecoded()) {
            return Optional.of(bidSize);
        }
        if (!askPrice.isDecoded()) {
            return Optional.of(askPrice);
        }
        if (!askSize.isDecoded()) {
            return Optional.of(askSize);
        }
        if (!quoteCondition.isDecoded()) {
            return Optional.of(quoteCondition);
        }
        if (!sipGeneratedUpdateFlag.isDecoded()) {
            return Optional.of(sipGeneratedUpdateFlag);
        }
        if (!luldBboIndicator.isDecoded()) {
            return Optional.of(luldBboIndicator);
        }
        if (!retailInterestIndicator.isDecoded()) {
            return Optional.of(retailInterestIndicator);
        }
        if (!nbboAppendageIndicator.isDecoded()) {
            return Optional.of(nbboAppendageIndicator);
        }
        if (!luldNationalBboIndicator.isDecoded()) {
            return Optional.of(luldNationalBboIndicator);
        }
        if (!finraAdfMpidAppendageIndicator.isDecoded()) {
            return Optional.of(finraAdfMpidAppendageIndicator);
        }
        if (!boloAppendageIndicator.isDecoded()) {
            return Optional.of(boloAppendageIndicator);
        }
        if (!oddLotAttachmentType.isDecoded()) {
            return Optional.of(oddLotAttachmentType);
        }
        if (!oddLotAttachmentCount.isDecoded()) {
            return Optional.of(oddLotAttachmentCount);
        }
        if (!nationalBboAppendageLongForm.isDecoded()) {
            return nationalBboAppendageLongForm.failedAt();
        }
        if (!finraAdfMpidAppendage.isDecoded()) {
            return finraAdfMpidAppendage.failedAt();
        }
        if (!boloAppendageMpidForm.isDecoded()) {
            return boloAppendageMpidForm.failedAt();
        }
        if (!utpAdfMpidOddLotAttachment.isDecoded()) {
            return Optional.of(utpAdfMpidOddLotAttachment.failedEntry().flatMap(UtpAdfMpidOddLotAttachmentEntry::failedAt).orElse(oddLotAttachmentCount));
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
            case "MarketCenterOriginator" -> Optional.of(marketCenterOriginator);
            case "SubMarketCenterId" -> Optional.of(subMarketCenterId);
            case "SipTimestamp" -> Optional.of(sipTimestamp);
            case "Timestamp" -> Optional.of(timestampField);
            case "ParticipantToken" -> Optional.of(participantToken);
            case "FinraAdfTimestamp" -> Optional.of(finraAdfTimestamp);
            case "Symbol" -> Optional.of(symbol);
            case "BidPrice" -> Optional.of(bidPrice);
            case "BidSize" -> Optional.of(bidSize);
            case "AskPrice" -> Optional.of(askPrice);
            case "AskSize" -> Optional.of(askSize);
            case "QuoteCondition" -> Optional.of(quoteCondition);
            case "SipGeneratedUpdateFlag" -> Optional.of(sipGeneratedUpdateFlag);
            case "LuldBboIndicator" -> Optional.of(luldBboIndicator);
            case "RetailInterestIndicator" -> Optional.of(retailInterestIndicator);
            case "NbboAppendageIndicator" -> Optional.of(nbboAppendageIndicator);
            case "LuldNationalBboIndicator" -> Optional.of(luldNationalBboIndicator);
            case "FinraAdfMpidAppendageIndicator" -> Optional.of(finraAdfMpidAppendageIndicator);
            case "BoloAppendageIndicator" -> Optional.of(boloAppendageIndicator);
            case "OddLotAttachmentType" -> Optional.of(oddLotAttachmentType);
            case "OddLotAttachmentCount" -> Optional.of(oddLotAttachmentCount);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof UtpCombinedQuoteMessageLongForm message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(nationalBboAppendageLongForm.diffFields(message.nationalBboAppendageLongForm));
        changed.addAll(finraAdfMpidAppendage.diffFields(message.finraAdfMpidAppendage));
        changed.addAll(boloAppendageMpidForm.diffFields(message.boloAppendageMpidForm));
        changed.addAll(utpAdfMpidOddLotAttachment.diffFields(message.utpAdfMpidOddLotAttachment));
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
            if (nationalBboAppendageLongFormPresent()) {
                builder.append(", ");
                nationalBboAppendageLongForm.toFormattedString(builder, options);
            }
            if (finraAdfMpidAppendagePresent()) {
                builder.append(", ");
                finraAdfMpidAppendage.toFormattedString(builder, options);
            }
            if (boloAppendageMpidFormPresent()) {
                builder.append(", ");
                boloAppendageMpidForm.toFormattedString(builder, options);
            }
            if (utpAdfMpidOddLotAttachmentPresent()) {
                builder.append(", ");
                utpAdfMpidOddLotAttachment.toFormattedString(builder, options);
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
        if (nationalBboAppendageLongFormPresent()) {
            nationalBboAppendageLongForm.toFormattedString(builder, nested);
        }
        if (finraAdfMpidAppendagePresent()) {
            finraAdfMpidAppendage.toFormattedString(builder, nested);
        }
        if (boloAppendageMpidFormPresent()) {
            boloAppendageMpidForm.toFormattedString(builder, nested);
        }
        if (utpAdfMpidOddLotAttachmentPresent()) {
            utpAdfMpidOddLotAttachment.toFormattedString(builder, nested);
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
        if (!(other instanceof UtpCombinedQuoteMessageLongForm message)) {
            return false;
        }
        return fields.equals(message.fields) && nationalBboAppendageLongForm.equals(message.nationalBboAppendageLongForm) && finraAdfMpidAppendage.equals(message.finraAdfMpidAppendage) && boloAppendageMpidForm.equals(message.boloAppendageMpidForm) && utpAdfMpidOddLotAttachment.equals(message.utpAdfMpidOddLotAttachment);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, nationalBboAppendageLongForm, finraAdfMpidAppendage, boloAppendageMpidForm, utpAdfMpidOddLotAttachment);
    }
}
